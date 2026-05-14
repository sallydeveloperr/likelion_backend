package com.likelion14.PBL_Spring.member.controller;

import com.likelion14.PBL_Spring.member.domain.role.Lion;
import com.likelion14.PBL_Spring.member.domain.role.Role;
import com.likelion14.PBL_Spring.member.dto.LionCreateRequest;
import com.likelion14.PBL_Spring.member.dto.LionResponse;
import com.likelion14.PBL_Spring.member.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.likelion14.PBL_Spring.member.domain.role.Staff;
import com.likelion14.PBL_Spring.member.dto.StaffCreateRequest;
import com.likelion14.PBL_Spring.member.dto.StaffResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.likelion14.PBL_Spring.member.dto.LionUpdateRequest;
import com.likelion14.PBL_Spring.member.dto.StaffUpdateRequest;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // POST /members/lions - Lion 등록
    @PostMapping("/lions")
    public ResponseEntity<LionResponse> createLion(@RequestBody LionCreateRequest request) {
        Role lion = memberService.createLion(request);

        if (lion == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(LionResponse.from((Lion) lion));
    }

    @PostMapping("/staffs")
    public ResponseEntity<StaffResponse> createStaff(
            @RequestBody StaffCreateRequest request
    ) {

        Role staff = memberService.createStaff(request);

        if (staff == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(StaffResponse.from((Staff) staff));
    }

    @GetMapping("/{name}")
    public ResponseEntity<Object> getMember(@PathVariable String name) {
        Role member = memberService.searchByName(name);

        if (member == null) {
            return ResponseEntity.notFound().build();
        }

//        if (member instanceof Lion lion) {
//            return ResponseEntity.ok(LionResponse.from(lion));
//        }
//
//        if (member instanceof Staff staff) {
//            return ResponseEntity.ok(StaffResponse.from(staff));
//        }

        return ResponseEntity.ok(toResponse(member));
    }

    private Object toResponse(Role role) {
        if (role instanceof Lion lion) {
            return LionResponse.from(lion);
        }else if (role instanceof Staff staff){
            return StaffResponse.from(staff);
        }
        return role;
    }

    @PutMapping("/lions/{name}")
    public ResponseEntity<LionResponse> updateLion(
            @PathVariable String name,
            @RequestBody LionUpdateRequest request
    ) {

        Role updated = memberService.updateLion(name, request);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                LionResponse.from((Lion) updated)
        );
    }

    @PutMapping("/staffs/{name}")
    public ResponseEntity<StaffResponse> updateStaff(
            @PathVariable String name,
            @RequestBody StaffUpdateRequest request
    ) {
        Role updated = memberService.updateStaff(name, request);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(StaffResponse.from((Staff) updated));
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<Void> deleteMember(@PathVariable String name) {
        boolean success = memberService.deleteMember(name);

        if (!success) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Object>> getAllMembers() {

        List<Role> members = memberService.getAllMembers();

        List<Object> response = new ArrayList<>();

        for (Role role : members) {

            if (role instanceof Lion lion) {
                response.add(LionResponse.from(lion));
            }

            else if (role instanceof Staff staff) {
                response.add(StaffResponse.from(staff));
            }
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<Object> searchMember(
            @RequestParam String name
    ) {

        Role member = memberService.searchByName(name);

        if (member == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(toResponse(member));
    }

}