package com.luis.curso.springboot.jpa.springboot_jpa;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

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

		create();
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
		// List<Person> persons = (List<Person>) repository.findAll();
		// List<Person> persons = (List<Person>) repository.findByProgrammingLanguage("Java");
		//List<Person> persons = (List<Person>) repository.buscarPorLenguaje("Java", "Andres");
		List<Person> persons = (List<Person>) repository.findByProgrammingLanguageAndName("Java", "Andres");

		persons.stream().forEach(person -> System.out.println(person));

		List<Object[]> personsValues = repository.obtenerPersonData();
		personsValues.stream().forEach(person -> System.out.println(person[0] + " experto en " + person[1]));
	}
}
