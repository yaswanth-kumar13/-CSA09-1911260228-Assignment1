package app;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class Main {
 enum Mode { IN_PERSON, TELECONSULTATION }
 enum Status { BOOKED, COMPLETED, CANCELLED }
 enum PaymentStatus { UNPAID, PAID }

 static class Patient {
  private final String id,name; private final int age; private final boolean emergency;
  Patient(String id,String name,int age,boolean emergency) {
   if(id==null||id.isBlank()) throw new IllegalArgumentException("Patient ID is required");
   if(name==null||name.isBlank()) throw new IllegalArgumentException("Patient name is required");
   if(age<1||age>120) throw new IllegalArgumentException("Age must be 1 to 120");
   this.id=id.trim(); this.name=name.trim(); this.age=age; this.emergency=emergency;
  }
  String getId(){return id;} String getName(){return name;} int getAge(){return age;}
  boolean isEmergency(){return emergency;} boolean isSenior(){return age>=60;}
  int priority(){return emergency?3:(isSenior()?2:1);}
 }
 static class Doctor {
  private final String id,name,speciality; private final BigDecimal fee; private final Set<LocalTime> slots;
  Doctor(String id,String name,String speciality,BigDecimal fee,Set<LocalTime> slots) {
   if(id==null||id.isBlank()||name==null||name.isBlank()) throw new IllegalArgumentException("Doctor ID and name required");
   if(fee==null||fee.signum()<0) throw new IllegalArgumentException("Fee cannot be negative");
   this.id=id;this.name=name;this.speciality=speciality;this.fee=fee;this.slots=new TreeSet<>(slots);
  }
  String getId(){return id;} String getName(){return name;} String getSpeciality(){return speciality;}
  BigDecimal getFee(){return fee;} Set<LocalTime> getSlots(){return Collections.unmodifiableSet(slots);}
 }
 static class Appointment {
  private final String id; private final Patient patient; private final Doctor doctor;
  private final LocalDate date; private final LocalTime time; private final Mode mode; private Status status=Status.BOOKED;
  Appointment(String id,Patient p,Doctor d,LocalDate date,LocalTime time,Mode mode){
   this.id=id;patient=p;doctor=d;this.date=date;this.time=time;this.mode=mode;
  }
  Patient getPatient(){return patient;} Doctor getDoctor(){return doctor;} LocalDate getDate(){return date;}
  LocalTime getTime(){return time;} Mode getMode(){return mode;} Status getStatus(){return status;}
  String getId(){return id;} void cancel(){status=Status.CANCELLED;} void complete(){status=Status.COMPLETED;}
 }
 static class Bill {
  private final String id; private final Appointment appointment; private final BigDecimal base,subsidy,total;
  private PaymentStatus status=PaymentStatus.UNPAID;
  Bill(String id,Appointment a,BigDecimal subsidy){
   if(subsidy==null||subsidy.signum()<0) throw new IllegalArgumentException("Invalid subsidy");
   base=a.getDoctor().getFee(); if(subsidy.compareTo(base)>0) throw new IllegalArgumentException("Subsidy exceeds fee");
   this.id=id;appointment=a;this.subsidy=subsidy;total=base.subtract(subsidy);
  }
  void markPaid(){status=PaymentStatus.PAID;}
  void print(){
   System.out.println("\n--- BILL "+id+" ---");
   System.out.println("Patient: "+appointment.getPatient().getName());
   System.out.println("Doctor: "+appointment.getDoctor().getName());
   System.out.println("Mode: "+appointment.getMode());
   System.out.println("Fee: Rs. "+base+" | Subsidy: Rs. "+subsidy+" | Total: Rs. "+total);
   System.out.println("Payment: "+status);
  }
 }
 static class QueueEntry { final Patient patient; final int token; final long sequence;
  QueueEntry(Patient p,int t,long s){patient=p;token=t;sequence=s;} }
 static class HealthCentre {
  private final Map<String,Patient> patients=new LinkedHashMap<>();
  private final Map<String,Doctor> doctors=new LinkedHashMap<>();
  private final List<Appointment> appointments=new ArrayList<>();
  private final List<QueueEntry> waiting=new ArrayList<>();
  private int nextToken=101,nextAppointment=1,nextBill=1; private long sequence=0;
  void addDoctor(Doctor d){doctors.put(d.getId(),d);}
  void register(Patient p){
   if(patients.putIfAbsent(p.getId(),p)!=null) throw new IllegalArgumentException("Duplicate patient ID");
   System.out.println("Registered "+p.getId()+" - "+p.getName());
  }
  Appointment book(String pid,String did,LocalDate date,LocalTime time,Mode mode){
   Patient p=patients.get(pid);Doctor d=doctors.get(did);
   if(p==null)throw new IllegalArgumentException("Register patient first");
   if(d==null)throw new IllegalArgumentException("Doctor not found");
   if(date.isBefore(LocalDate.now()))throw new IllegalArgumentException("Date is in the past");
   if(!d.getSlots().contains(time))throw new IllegalArgumentException("Time not in doctor schedule");
   for(Appointment a:appointments) if(a.getStatus()==Status.BOOKED&&a.getDoctor().getId().equals(did)
      &&a.getDate().equals(date)&&a.getTime().equals(time))
    throw new IllegalArgumentException("Doctor already booked at this time");
   Appointment a=new Appointment("A"+nextAppointment++,p,d,date,time,mode);appointments.add(a);
   int token=nextToken++;waiting.add(new QueueEntry(p,token,sequence++));
   System.out.println("Booked "+a.getId()+"; token "+token+"; mode "+mode);return a;
  }
  QueueEntry nextPatient(){
   if(waiting.isEmpty()){System.out.println("Waiting queue is empty");return null;}
   waiting.sort(Comparator.<QueueEntry>comparingInt(e->e.patient.priority()).reversed().thenComparingLong(e->e.sequence));
   QueueEntry e=waiting.remove(0);System.out.println("Next: "+e.patient.getName()+" (token "+e.token+")");return e;
  }
  Bill generateBill(Appointment a,boolean eligible){
   if(a.getStatus()!=Status.BOOKED)throw new IllegalArgumentException("Appointment is not active");
   BigDecimal subsidy=eligible?a.getDoctor().getFee().multiply(new BigDecimal("0.20")):BigDecimal.ZERO;
   Bill b=new Bill("B"+nextBill++,a,subsidy);b.print();return b;
  }
  void summary(){
   long active=appointments.stream().filter(a->a.getStatus()==Status.BOOKED).count();
   System.out.println("\n--- DAILY SUMMARY ---");
   System.out.println("Patients: "+patients.size()+" | Appointments: "+appointments.size()
      +" | Active: "+active+" | Waiting: "+waiting.size()+" | Doctors: "+doctors.size());
  }
 }
 public static void main(String[] args){
  HealthCentre c=new HealthCentre();
  Doctor d=new Doctor("D101","Dr. Meera","General Medicine",new BigDecimal("500.00"),
    new LinkedHashSet<>(Arrays.asList(LocalTime.of(9,0),LocalTime.of(9,30),LocalTime.of(10,0))));
  c.addDoctor(d);
  Patient p1=new Patient("P101","Arun",25,false),p2=new Patient("P102","Lakshmi",67,false),
          p3=new Patient("P103","Ravi",40,true);
  c.register(p1);c.register(p2);c.register(p3);
  LocalDate date=LocalDate.now().plusDays(1);
  Appointment a=c.book("P101","D101",date,LocalTime.of(9,0),Mode.IN_PERSON);
  c.book("P102","D101",date,LocalTime.of(9,30),Mode.TELECONSULTATION);
  c.book("P103","D101",date,LocalTime.of(10,0),Mode.IN_PERSON);
  System.out.println("\nQueue priority demonstration:");
  c.nextPatient();c.nextPatient();c.nextPatient();
  Bill bill=c.generateBill(a,true);bill.markPaid();bill.print();c.summary();
 }
}
