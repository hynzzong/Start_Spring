package hello.hello_spring.domain;

public class Member{

    private Long id;    //id는 사용자가 정의한 것이 아닌 컴퓨터가 식별하는 번호
    private String name;    //사용자가 정의

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}

