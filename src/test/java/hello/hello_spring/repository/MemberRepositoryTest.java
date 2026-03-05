package hello.hello_spring.repository;

import hello.hello_spring.domain.Member;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.internal.stubbing.defaultanswers.ReturnsMoreEmptyValues;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class MemberRepositoryTest { //MemberRepository의 함수를 테스트하기 위해. 전체 어플리케이션을 test하는 것보다 효율적임

    MemoryMemberRepository repository = new MemoryMemberRepository();

    @AfterEach  // 메서드가 실행이 끝날 때마다 실행
    public void afterEach(){    // 테스트는 임의의 순서로 실행되기 때문에, 순서와 관계없이 서로 의존 관계 없이 설계되어야한다.
        repository.clearStore();
    }

    @Test
    public void save() {
        Member member = new Member();
        member.setName("spring");

        repository.save(member);

        Member result = repository.findById(member.getId()).get();  // 뒤에 get은 Optional 형이기 때문에 붙은거임.
        assertThat(result).isEqualTo(member);   // 둘이 같은지 확인. 다를시에 오류 코드
    }

    @Test
    public void findByName(){
        Member member1 = new Member();
        member1.setName("spring1");
        repository.save(member1);

        Member member2 = new Member();
        member2.setName("spring2");
        repository.save(member2);

        Member result = repository.findByName("spring1").get();

        assertThat(result).isEqualTo(member1);
    }

    @Test
    public void findAll(){
        Member member1 = new Member();
        member1.setName("spring1");
        repository.save(member1);

        Member member2 = new Member();
        member2.setName("spring2");
        repository.save(member2);

        List<Member> result = repository.findAll();

        assertThat(result.size()).isEqualTo(2);
    }
}

