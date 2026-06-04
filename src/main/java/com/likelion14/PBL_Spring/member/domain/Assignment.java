package com.likelion14.PBL_Spring.member.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Entity
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    // 이 엔티티가 N쪽입니다.
    // 이 필드를 DB에 member_id라는 이름의 외래 키로 설정합니다.
    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

    public Assignment(String title, String description, Member member) {
        this.title = title;
        this.description = description;
        this.member = member;
    }

    // 수정용 메서드
    public void updateInfo(String title, String description) {
        this.title = title;
        this.description = description;
    }
}