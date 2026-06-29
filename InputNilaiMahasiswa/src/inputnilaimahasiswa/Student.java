/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inputnilaimahasiswa;

import java.util.ArrayList;

/**
 *
 * @author hp
 */
public class Student extends Person {
    
   private final String nim;
   private final String studyProgram;
   private final ArrayList<KRS> krsList;
   
   public Student(String idCard, String name, String nim, String studyProgram) {
       
       super(idCard, name);
       
       this.nim = nim;
       this.studyProgram = studyProgram;
       krsList = new ArrayList<>();
   }
   
   @Override
   public String toString() {
       return this.name;
   }
   public String getNim() {
       return nim;
   }
   
   public String getName() {
       return name;
   }
   public String getStudyProgram() {
    return studyProgram;
   }
   public void addKRS(KRS krs){
    krsList.add(krs);
   }
}
