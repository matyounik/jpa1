package jpa1;

import jakarta.persistence.*;

@Entity
@Table(name="SimpleClients")
@EntityListeners(SimpleClient.ClientListener.class)
public class SimpleClient {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="myid")
    private long id;

    @Column(nullable = false)
    private String name;

    //@Column(name="age")
    private int age;

    public SimpleClient() {}

    public SimpleClient(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "SimpleClient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public static class ClientListener {
        @PrePersist
        public void prePersist(SimpleClient c) {
            System.out.println("[Callback] About to persist: " + c.getName());
        }

        @PostLoad
        public void postLoad(SimpleClient c) {
            System.out.println("[Callback] Loaded from DB: " + c);
        }
    }
}
