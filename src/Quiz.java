import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


/**
 * this class stores question answer pair so that they can be easily accessed
 */
public class Quiz {

    private static final Logger logger = LogManager.getLogger(Quiz.class);
    ArrayList<QuestionAnswerPair> questionAnswerPairList = new ArrayList<>();

    void setQuestions() {
        try {
            File file = new File("src/questions.txt");
            Scanner sc = new Scanner(file);
            for (int i = 0; i < 10; i++) {
                QuestionAnswerPair questionAnswerPair = new QuestionAnswerPair();
                questionAnswerPair.question = sc.nextLine();
                questionAnswerPairList.add(questionAnswerPair);
            }
        }
        catch (Exception e){
            logger.error("Could not find file",e);
        }

    }

    void inputAnswers(){
        Scanner sc = new Scanner(System.in);
        for(int i=0; i<questionAnswerPairList.size(); i++){
            System.out.println(questionAnswerPairList.get(i).question);
            questionAnswerPairList.get(i).answer=sc.nextLine();
        }
    }
}