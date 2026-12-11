package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Annex office courtyard","Facilities reviewer west","Office retrofit","Logged","SOUND-17",LocalDate.now().plusDays(2),"The fictional office sample was eight decibels above the quiet baseline.",8,5));
  repo.insert("2",new DeskRecord.Input("West block boundary","Facilities reviewer desk","Housing block","Rechecking","SOUND-18",LocalDate.now().plusDays(6),"The housing review shows a nine decibel rise in the controlled example.",9,7));
  repo.insert("3",new DeskRecord.Input("Library hall follow-up","Facilities reviewer north","Community hall","Reviewed","SOUND-19",LocalDate.now().plusDays(10),"The hall example recorded a three decibel rise against the five decibel internal limit.",3,5));
  repo.insert("4",new DeskRecord.Input("East office background check","Facilities reviewer west","Office retrofit","Logged","SOUND-21",LocalDate.now().plusDays(14),"The follow-up sample was seven decibels above the earlier reading.",7,5));
  repo.insert("5",new DeskRecord.Input("Canal housing evening check","Facilities reviewer desk","Housing block","Rechecking","SOUND-22",LocalDate.now().plusDays(18),"The evening check produced a ten decibel rise at the same sample point.",10,7));
  repo.insert("6",new DeskRecord.Input("Community room sample review","Facilities reviewer north","Community hall","Reviewed","SOUND-23",LocalDate.now().plusDays(22),"A four decibel rise was recorded below the internal review limit of six.",4,6));
  }};
 }
}
