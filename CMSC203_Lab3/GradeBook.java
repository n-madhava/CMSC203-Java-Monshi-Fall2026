import java.util.ArrayList;

public class GradeBook
{
   private double[] scores;
   private int scoresSize;

   /**
      Constructs a gradebook with no scores and a given capacity.
      @capacity the maximum number of scores in this gradebook
   */
   public GradeBook(int capacity)
   {
      scores = new double[capacity];
      scoresSize = 0;
   }

   /**
      Adds a score to this gradebook.
      @param score the score to add
      @return true if the score was added, false if the gradebook is full
   */
   public boolean addScore(double score)
   {
      if (scoresSize < scores.length)
      {
         scores[scoresSize] = score;
         scoresSize++;
         return true;
      }
      else
         return false;      
   }

   /**
      Computes the sum of the scores in this gradebook.
      @return the sum of the scores
   */
   public double sum()
   {
      double total = 0;
      for (int i = 0; i < scoresSize; i++)
      {
         total = total + scores[i];
      }
      return total;
   }
      
   /**
      Gets the minimum score in this gradebook.
      @return the minimum score, or 0 if there are no scores.
   */
   public double minimum()
   {
      if (scoresSize == 0) return 0;
      double smallest = scores[0];
      for (int i = 1; i < scoresSize; i++)
      {
         if (scores[i] < smallest)
         {
            smallest = scores[i];
         }
      }
      return smallest;
   }

   /**
      Gets the final score for this gradebook.
      @return the sum of the scores, with the lowest score dropped if 
      there are at least two scores, or 0 if there are no scores.
   */
   public double finalScore() 
   {
      if (scoresSize == 0)
         return 0;
      else if (scoresSize == 1)
         return scores[0];
      else
         return sum() - minimum();
   }
   
   /**
    * Returns the current number of scores stored in the grade book.
    * 
    * @return <code>scoresSize</code>, the count of scores currently stored.
    */
   public int getScoresSize()
   {
	   return scoresSize; 
   }
   
   /**
    * Formats the individual scores in the grade book in a single line,
    * separated by a space.
    * 
    * @return <code>result</code>, a <code>String</code> containing each score from 
    * index 0 through scoresSize - 1, each separated by a space.
    */
   @Override 
   public String toString()
   {
	   String result = ""; 
	   for (int i = 0; i < scoresSize; i++)
	   {
		   result += scores[i] + " ";
		   
		    
		   
//		    // if I didn't want the last score to have a trailing space:
//		   if (i < scoresSize - 1)
//		   {
//			   result += " ";
//		   }
		 
		   
	   }
	   return result; 
   }
}

