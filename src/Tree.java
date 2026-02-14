import java.util.ArrayList;
import java.util.List;

class PersonInfo {
    String name;
    PersonInfo father;
    PersonInfo mother;
    List<PersonInfo> children;

    PersonInfo(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }

    void addChild(PersonInfo child) {
        this.children.add(child);
    }
}

public class Tree {
    public static void main(String[] args) {

        PersonInfo grandFather = new PersonInfo("Grandfather");
        PersonInfo grandMother = new PersonInfo("Grandmother");

        PersonInfo father = new PersonInfo("Father");
        father.father = grandFather;
        father.mother = grandMother;

        grandFather.addChild(father);
        grandMother.addChild(father);
        PersonInfo child1 = new PersonInfo("Child 1");
        PersonInfo child2 = new PersonInfo("Child 2");

        father.addChild(child1);
        father.addChild(child2);

        System.out.println("Father: " + father.name);
        System.out.println("Grandfather: " + father.father.name);

        System.out.println("Children:");
        for (PersonInfo c : father.children) {
            System.out.println(" - " + c.name);
        }
    }
}
