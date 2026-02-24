package W16;

import java.util.ArrayList;
import java.util.List;

public class CensusProcessor {

    public static void main(String[] args) {
        String[] csvData = {
            "Name,Age,School,Grade,Citizenship,Phone",
            "Ram Bahadur Thapa,18,Itahari Int. College,12,01-0012345,9841234567",
            "Sita Kumari Rai,17,Itahari Int. College,11,01-0054321,9807654321",
            "Hari Prasad Sharma,19,ICK College,12,02-0098765,9812345678",
            "Gita Devi Tamang,16,ICP College,10,03-0011111,9800000000",
            "Bikash Kumar Limbu,18,Itahari Int. College,12,01-0077777,9841111111",
            "Anita Rai,17,ICK College,11,04-002222,981234",
            "Deepak Shah,20,ICP College,12,01-00ABCDE,9867890123"
        };

       
        Student[] students = parseCSV(csvData);

       
        System.out.println(generateCensusReport(students));
    }

    
    public static Student[] parseCSV(String[] csvData) {
        
        Student[] students = new Student[csvData.length - 1];

        for (int i = 1; i < csvData.length; i++) {
            String[] fields = csvData[i].split(",");
            
           
            String name = fields[0].trim();
            int age = Integer.parseInt(fields[1].trim());
            String school = fields[2].trim();
            int grade = Integer.parseInt(fields[3].trim());
            String citizenship = fields[4].trim();
            String phone = fields[5].trim();

            students[i - 1] = new Student(name, age, school, grade, citizenship, phone);
        }
        return students;
    }

    
    public static boolean isValidCitizenship(String cit) {
        
        if (cit == null || cit.length() != 10) return false;

        
        if (!Character.isDigit(cit.charAt(0)) || !Character.isDigit(cit.charAt(1))) return false;

        
        if (cit.charAt(2) != '-') return false;

        
        for (int i = 3; i < 10; i++) {
            if (!Character.isDigit(cit.charAt(i))) return false;
        }

        return true;
    }

   
    public static List<Student> findBySchool(Student[] students, String school) {
        List<Student> results = new ArrayList<>();
        for (Student s : students) {
            if (s.getSchool().equalsIgnoreCase(school)) results.add(s);
        }
        return results;
    }

    public static int countByGrade(Student[] students, int grade) {
        int count = 0;
        for (Student s : students) {
            if (s.getGrade() == grade) count++;
        }
        return count;
    }

    public static double averageAge(Student[] students) {
        double sum = 0;
        for (Student s : students) sum += s.getAge();
        return sum / students.length;
    }

    public static Student findLongestName(Student[] students) {
        Student longest = students[0];
        for (Student s : students) {
            if (s.getName().length() > longest.getName().length()) {
                longest = s;
            }
        }
        return longest;
    }

   
    public static String generateCensusReport(Student[] students) {
        StringBuilder report = new StringBuilder();
        int validCount = 0;

        report.append("============================================================\n");
        report.append("            MINISTRY OF EDUCATION CENSUS REPORT             \n");
        report.append("============================================================\n");

        report.append(String.format("%-6s | %-20s | %-5s | %-8s | %-8s\n", "Init", "Full Name", "Age", "Grade", "Status"));
        report.append("------------------------------------------------------------\n");

        for (Student s : students) {
            boolean valid = isValidCitizenship(s.getCitizenship());
            if (valid) validCount++;
            
            report.append(String.format("%-6s | %-20s | %-5d | %-8d | %-8s\n", 
                s.getNameInitials(), s.getName(), s.getAge(), s.getGrade(), (valid ? "VALID" : "INVALID")));
        }

        report.append("------------------------------------------------------------\n");
        report.append(String.format("Total Records: %d | Valid: %d | Invalid: %d\n", 
            students.length, validCount, (students.length - validCount)));
        report.append("============================================================\n");
        
      
        report.append("STATISTICS:\n");
        report.append(String.format("- Average Student Age: %.2f\n", averageAge(students)));
        report.append(String.format("- Longest Name: %s\n", findLongestName(students).getName()));
        report.append(String.format("- Students in Grade 12: %d\n", countByGrade(students, 12)));
        
        return report.toString();
    }
}
