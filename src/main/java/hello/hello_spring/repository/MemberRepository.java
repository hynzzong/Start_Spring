package hello.hello_spring.repository;

import hello.hello_spring.domain.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {
    Member save(Member member);
    Optional<Member> findById(Long id); //Optional은 null값을 반환할 때 유용.
    Optional<Member> findByName(String name);
    List<Member> findAll(); //저장된 모든 id, name 반환
}
