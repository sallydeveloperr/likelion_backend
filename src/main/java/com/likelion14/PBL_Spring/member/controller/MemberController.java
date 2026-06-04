package com.likelion14.PBL_Spring.member.controller;

import com.likelion14.PBL_Spring.member.domain.Member;
import com.likelion14.PBL_Spring.member.dto.LionCreateRequest;
import com.likelion14.PBL_Spring.member.dto.LionUpdateRequest;
import com.likelion14.PBL_Spring.member.dto.MemberResponse;
import com.likelion14.PBL_Spring.member.dto.StaffCreateRequest;
import com.likelion14.PBL_Spring.member.dto.StaffUpdateRequest;
import com.likelion14.PBL_Spring.member.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // Lion 등록
    @PostMapping("/lions")
    public ResponseEntity<MemberResponse> createLion(@RequestBody LionCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(MemberResponse.from(memberService.createLion(request)));
    }

    // Staff 등록
    @PostMapping("/staffs")
    public ResponseEntity<MemberResponse> createStaff(@RequestBody StaffCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(MemberResponse.from(memberService.createStaff(request)));
    }

    // 전체 member 조회
    @Operation(summary = "전체 멤버 검색")
    @GetMapping
    public ResponseEntity<List<MemberResponse>> getAllMembers(@RequestParam(required = false) String part) {
        List<MemberResponse> responses;

        if (part != null) {
            responses = memberService.getMembersByPart(part).stream()
                    .map(MemberResponse::from)
                    .toList();
        } else {
            responses = memberService.getAllMembers().stream()
                    .map(MemberResponse::from)
                    .toList();
        }

        return ResponseEntity.ok(responses);
    }

    // member id로 단건 조회
    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> getMember(@PathVariable Long id) {
        return ResponseEntity.ok(MemberResponse.from(memberService.findById(id)));
    }

    // member 이름으로 단건 조회
    @GetMapping("/search")
    public ResponseEntity<MemberResponse> searchByName(@RequestParam("name") String name) {
        return ResponseEntity.ok(MemberResponse.from(memberService.searchByName(name)));
    }

    // Lion 수정
    @PutMapping("/lions/{id}")
    public ResponseEntity<MemberResponse> updateLion(@PathVariable Long id,
                                                     @RequestBody LionUpdateRequest request) {
        return ResponseEntity.ok(MemberResponse.from(memberService.updateLion(id, request)));
    }

    // Staff 수정
    @PutMapping("/staffs/{id}")
    public ResponseEntity<MemberResponse> updateStaff(@PathVariable Long id,
                                                      @RequestBody StaffUpdateRequest request) {
        return ResponseEntity.ok(MemberResponse.from(memberService.updateStaff(id, request)));
    }

    // member 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id) {
        memberService.deleteMember(id);
        return ResponseEntity.noContent().build();
    }
}
