package com.sk.HopitalErp.myDataCollection;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;

import com.sk.HopitalErp.Entities.Patient;

public class PatientStore {

	public static List<Patient> patientList=new ArrayList<Patient>();

	public static Patient getPatientById(Integer patientId) {
		
		for(Patient p  : patientList) {
			if(p.getP_id() == patientId) {
				return p ;
			}
		}
		
		return null;
	}

	public static Boolean deletePatientById(Integer patientId) {
		
		return patientList.removeIf(patient -> patient.getP_id() == patientId  );
	}

	public static Patient updatePatient(Integer patientId, Patient ptoUpdate) {
		
		for(Patient p  : patientList) {
			if(p.getP_id() == patientId) {

				 p.setP_name(ptoUpdate.getP_name());
                 p.setP_add(ptoUpdate.getP_add());
                 p.setP_mobileNo(ptoUpdate.getP_mobileNo());
                
                 return p; // updated patient

			}
		}
		
		return null;
	}

	public static Integer getMaxId() {
		// TODO Auto-generated method stub
		return patientList.size() + 1;
	}
	
}
