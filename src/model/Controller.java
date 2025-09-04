package model;

public class Controller {

    private Person[] persons;
    private Pokemon pokemon;

    public Controller(int nPersons, String pokemonName) {
        this.persons = new Person[nPersons];
        this.pokemon = new Pokemon(pokemonName);
    }

    public Pokemon getPokemon() {
        return pokemon;
    }

    public void setPokemon(Pokemon pokemon) {
        this.pokemon = pokemon;
    }

    public void addPerson(int index, String name, String pokemonType) {
        if (index >= 0 && index < persons.length) {
            persons[index] = new Person(name, pokemonType);
        }
    }

    public Person getPerson(int index) {
        if (index >= 0 && index < persons.length) {
            return persons[index];
        }
        return null;
    }

    public Person[] getPersons() {
        return persons;
    }
}
