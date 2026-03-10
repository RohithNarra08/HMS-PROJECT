package com.codegnan.mapper;

import com.codegnan.dto.DoctorDto;
import com.codegnan.entity.Doctor;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-06T17:14:16+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class DoctorMapperImpl implements DoctorMapper {

    @Override
    public DoctorDto toDto(Doctor doctor) {
        if ( doctor == null ) {
            return null;
        }

        DoctorDto doctorDto = new DoctorDto();

        doctorDto.setDoctorId( doctor.getId() );
        doctorDto.setEmailAddress( doctor.getEmail() );
        doctorDto.setPhone( doctor.getMobile() );
        doctorDto.setFieldSpeciality( doctor.getSpecialization() );
        doctorDto.setYrsExperience( doctor.getExperience() );
        doctorDto.setQualifications( doctor.getDegrees() );
        doctorDto.setMonthlyPay( doctor.getSalary() );
        doctorDto.setEncounterIds( mapVisitIds( doctor.getVisits() ) );
        doctorDto.setName( doctor.getName() );
        doctorDto.setGender( doctor.getGender() );

        return doctorDto;
    }

    @Override
    public Doctor toEntity(DoctorDto dto) {
        if ( dto == null ) {
            return null;
        }

        Doctor doctor = new Doctor();

        doctor.setId( dto.getDoctorId() );
        doctor.setEmail( dto.getEmailAddress() );
        doctor.setMobile( dto.getPhone() );
        doctor.setSpecialization( dto.getFieldSpeciality() );
        doctor.setExperience( dto.getYrsExperience() );
        doctor.setDegrees( dto.getQualifications() );
        doctor.setSalary( dto.getMonthlyPay() );
        doctor.setName( dto.getName() );
        doctor.setGender( dto.getGender() );

        return doctor;
    }
}
