package com.likelion14.PBL_Spring.member.dto;

public class StaffCreateRequest {
    private String name;
    private String major;
    private int generation;
    private String part;
    private String position;
    private String studentId;  // 추가

    public String getName() { return name; }
    public String getMajor() { return major; }
    public int getGeneration() { return generation; }
    public String getPart() { return part; }
    public String getPosition() { return position; }
    public String getStudentId() { return studentId; }  // 추가
}