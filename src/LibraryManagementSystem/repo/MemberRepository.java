package LibraryManagementSystem.repo;

import LibraryManagementSystem.domain.Member;

import java.util.Optional;

public interface MemberRepository {
    void save(Member member);
    Optional<Member> findById(String memberId);
}
