package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Patient1 {
    String patientID;
    String name;

    // Parent constructor
    Patient1(String patientID, String name) {
        this.patientID = patientID;
        this.name = name;
        System.out.println("Patient1 constructor called");
    }

    void showBill() {
        System.out.println("PatientID : " + patientID);
        System.out.println("name : " + name);
    }
}

class InsuredPatient1 extends Patient1 {
    String insuredCompany;

    // Child constructor
    InsuredPatient1(String patientID, String name, String insuredCompany) {
        super(patientID, name);          // must be the first line
        this.insuredCompany = insuredCompany;
        System.out.println("InsuredPatient1 constructor called");
    }

    void showBill() {
        super.showBill();
        System.out.println("insuredCompany : " + insuredCompany);
    }
}

public class SuperOnConstructor {
    public static void main(String[] args) {
        InsuredPatient1 insuredCompany = new InsuredPatient1("p34", "sunil", "Star Health");
        insuredCompany.showBill();
    }
}