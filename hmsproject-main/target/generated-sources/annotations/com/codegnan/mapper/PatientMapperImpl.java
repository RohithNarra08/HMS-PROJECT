package com.codegnan.mapper;

import com.codegnan.dto.PatientDto;
import com.codegnan.entity.Patient;
import java.text.SimpleDateFormat;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-06T17:14:16+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class PatientMapperImpl implements PatientMapper {

    @Override
    public PatientDto toDto(Patient patient) {
        if ( patient == null ) {
            return null;
        }

        PatientDto patientDto = new PatientDto();

        patientDto.setPatientId( patient.getId() );
        patientDto.setEmailAddress( patient.getEmail() );
        patientDto.setPhone( patient.getMobile() );
        if ( patient.getRegDate() != null ) {
            patientDto.setRegistrationDateStr( new SimpleDateFormat( "dd-MM-yyyy" ).format( patient.getRegDate() ) );
        }
        patientDto.setPatientAge( patient.getAge() );
        patientDto.setEncounterIds( mapVisitIds( patient.getVisits() ) );
        patientDto.setName( patient.getName() );
        patientDto.setGender( patient.getGender() );

        return patientDto;
    }

    @Override
    public Patient toEntity(PatientDto dto) {
        if ( dto == null ) {
            return null;
        }

        Patient patient = new Patient();

        patient.setId( dto.getPatientId() );
        patient.setEmail( dto.getEmailAddress() );
        patient.setMobile( dto.getPhone() );
        patient.setRegDate( dto.getRegistrationDateStr() );
        patient.setAge( dto.getPatientAge() );
        patient.setName( dto.getName() );
        patient.setGender( dto.getGender() );

        return patient;
    }
}
