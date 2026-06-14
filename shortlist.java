package pattern;
import java.util.*;
		public class shortlist{
		    public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        int n = sc.nextInt();
		        int shortlisted = 0;
		        double maxScore = 0;

		        for(int i = 0; i < n; i++) {

		            int year = sc.nextInt();
		            int aptitude = sc.nextInt();
		            int coding = sc.nextInt();
		            int technical = sc.nextInt();

		            double finalScore =
		                    aptitude * 0.2 +
		                    coding * 0.5 +
		                    technical * 0.3;

		            if((year == 2024 || year == 2025 || year == 2026) &&
		               coding >= 60 &&
		               technical >= 50 &&
		               finalScore >= 70) {

		                shortlisted++;

		                if(finalScore > maxScore) {
		                    maxScore = finalScore;
		                }
		            }
		        }

		        if(shortlisted == 0) {
		            System.out.println("0 0");
		        } else {
		            System.out.println(shortlisted + " " + (int)maxScore);
		        }

		        sc.close();
		    }
		

	}


