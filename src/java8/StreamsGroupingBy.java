package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StreamsGroupingBy {

    public static void main(String[] args) {
        List<Person> listPersons = Arrays.asList(
                new Person("1", "dallas", "TX"),
                new Person("2", "austin", "TX"),
                new Person("2", "dallas", "TX"),
                new Person("2", "euless", "PA"),
                new Person("2", "euless", "TX")
        );
        System.out.println(" -- Original size : " + listPersons.size());
        System.out.println("Count TX persons : " + listPersons.stream().filter(i -> "TX".equals(i.state)).count());
        System.out.println("Count dallas persons : " + listPersons.stream().filter(i -> "dallas".equals(i.city)).count());

        // classify/ group Person objects by state and city,
        Map<String, Map<String, List<Person>>> peopleByStateAndCity = listPersons.stream()
                .collect(Collectors.groupingBy(Person::getState,
                            Collectors.groupingBy(Person::getCity)));
        System.out.println(peopleByStateAndCity);
//        listPersons.stream().collect()
    }


    public static class Person{
        String name;
        String city;
        String state;

        public String getName() {
            return name;
        }
        public String getCity() {
            return city;
        }
        public String getState() {
            return state;
        }

        public Person(String name, String city, String state) {
            this.name = name;
            this.city = city;
            this.state = state;
        }
    }
}