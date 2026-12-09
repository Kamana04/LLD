package LibraryManagementSystem.repo;

import LibraryManagementSystem.domain.Member;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryMemberRepository implements MemberRepository{

    private final Map<String,Member> members = new ConcurrentHashMap<>();

    @Override
    public void save(Member member) {
        members.put(member.getMemberId(), member);

    }

    @Override
    public Optional<Member> findById(String memberId) {
        return Optional.ofNullable(members.get(memberId));
    }
}
