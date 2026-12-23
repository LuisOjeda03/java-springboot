package com.luis.curso.springboot.jpa.springboot_jpa;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import com.luis.curso.springboot.jpa.springboot_jpa.dto.PersonDTO;
import com.luis.curso.springboot.jpa.springboot_jpa.entities.Person;
import com.luis.curso.springboot.jpa.springboot_jpa.repositories.PersonRepository;

@SpringBootApplication
public class SpringbootJpaApplication implements CommandLineRunner {

	private final PersonRepository repository;

	SpringbootJpaApplication(PersonRepository repository) {
		this.repository = repository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringbootJpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// list();
		
		// findOne();

		// create();

		// update();

		// delete2();

		// personalizedQueries();

		personalizedQueries2();
	}

	@Transactional
	public void personalizedQueries2(){
		System.out.println("=============== Consulta por Objeto Persona y Lenguaje de Prog. ===============");
		List<Object[]> personsRegs = repository.findAllMixPerson();

		personsRegs.forEach(reg -> {
			System.out.println("programmingLanguage= " + reg[1] + ", person= " + reg[0]);
		});

		System.out.println("=============== Consulta que Puebla y devuelve objetos Person ===============");
		List<Person> persons = repository.findAllObjectPersonPersonalized();

		persons.forEach(System.out::println);

		System.out.println("Consulta que puebla y devuelve objetos DTO de una clase personalizada");
		List<PersonDTO> personDTO = repository.findAllPersonDTOPersonalized();

		personDTO.forEach(System.out::println);
	}

	@Transactional(readOnly = true)
	public void personalizedQueries(){
		Scanner sc = new Scanner(System.in);
		System.out.println("=============== Consulta de nombre por ID ===============");
		System.out.print("ID de la persona a buscar: ");
		Long id = sc.nextLong();
		sc.close();
		System.out.println("=============== Solo el nombre ===============");
		String name = repository.getNameById(id);
		System.out.println(name);

		System.out.println("=============== Solo el ID ===============");
		Long idDb = repository.getIdById(id);
		System.out.println(id);

		System.out.println("=============== Nombre completo ===============");
		String fullname = repository.getFullNameById(idDb);
		System.out.println(fullname);

		System.out.println("=============== Consulta de datos personalizados ===============");
		Object[] personReg = (Object[]) repository.obtenerPersonDataById(id);
		System.out.println("ID= " + personReg[0] + ", nombre= " + personReg[1] + ", apellido= " + personReg[2] + ", lenguaje= " + personReg[3]);

		System.out.println("=============== Consulta por campos personalizados ===============");
		List<Object[]> regs = repository.obtenerPersonDataList();

		regs.stream().forEach(p -> System.out.println("ID= " + p[0] + ", nombre= " + p[1] + ", apellido= " + p[2] + ", lenguaje= " + p[3]));
	}

	@Transactional
	public void delete(){
		
		Scanner sc = new Scanner(System.in);

		System.out.print("Ingrese el ID a eliminar: ");
		Long id = sc.nextLong();
		list();

		Optional<Person> optionalPerson = repository.findById(id);

		/* 
			if(optionalPerson.isPresent()){
				repository.delete(optionalPerson.get());
			} else {
				System.out.println("El usuario no existe.");
			}
		*/
		optionalPerson.ifPresentOrElse(person -> repository.delete(person), () -> System.out.println("El usuario no existe"));

		list();
		sc.close();
	}

	@Transactional
	public void delete2(){
		
		Scanner sc = new Scanner(System.in);

		System.out.print("Ingrese el ID a eliminar: ");
		Long id = sc.nextLong();
		list();
		repository.deleteById(id);
		list();
		sc.close();
	}

	@Transactional
	public void update(){
		Scanner sc = new Scanner(System.in);
		System.out.print("Ingrese el ID de la persona a editar: ");
		long id = sc.nextLong();

		Optional<Person> optionalPerson = repository.findById(id);
		optionalPerson.ifPresent(person -> {

			System.out.println(person.toString());

			System.out.print("Ingrese el lenguaje de programación a editar: ");
			String programmingLanguage = sc.next();
			person.setProgrammingLanguage(programmingLanguage);
			Person personDb = repository.save(person);
			System.out.println(personDb.toString());
		});
		if(optionalPerson.isEmpty()){
			System.out.println("El usuario no existe.");
		}
		sc.close();
	}

	@Transactional
	public void create() {
		Scanner sc = new Scanner(System.in);

		System.out.print("Nombre de la persona: ");
		String name = sc.nextLine();
		System.out.print("Apellido de la persona: ");
		String lastname = sc.nextLine();
		System.out.print("Lenguaje de programación preferido: ");
		String programmingLanguage = sc.nextLine();

		sc.close();

		// Cuando el ID es nulo, se crea un nuevo registro en la base de datos
		Person person = new Person(null, name, lastname, programmingLanguage);
		// Cuando se crea un nuevo registro, .save regresa el registro nuevo
		Person personNew = repository.save(person);
		System.out.println(personNew);

		repository.findById(personNew.getId()).ifPresent(System.out::println);
	}

	// Transaccion de solo lectura:
	@Transactional(readOnly = true)
	public void findOne(){

		// Manera numero 1
		Person person = null;
		Optional<Person> optionalPerson = repository.findById(1L);
		if(optionalPerson.isPresent()) {
			person = optionalPerson.get();
		}
		System.out.println(person);

		// Manera numero 2
		repository.findById(1L).ifPresent(System.out::println);

		// --------------
		repository.findOne(1L).ifPresent(System.out::println);

		repository.findOneLikeName("ri").ifPresent(System.out::println);
	}

	@Transactional(readOnly = true)
	public void list(){
		List<Person> persons = (List<Person>) repository.findAll();
		// List<Person> persons = (List<Person>) repository.findByProgrammingLanguage("Java");
		// List<Person> persons = (List<Person>) repository.buscarPorLenguaje("Java", "Andres");
		// List<Person> persons = (List<Person>) repository.findByProgrammingLanguageAndName("Java", "Andres");

		persons.stream().forEach(person -> System.out.println(person));

		// List<Object[]> personsValues = repository.obtenerPersonData();
		// personsValues.stream().forEach(person -> System.out.println(person[0] + " experto en " + person[1]));
	}
}
