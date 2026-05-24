package ecommerceproject.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry  implements IRetryAnalyzer{

    int count = 0;
    int maxTry = 1;

    @Override
    public boolean retry(ITestResult result) {
        // TODO Auto-generated method stub
        if(count<maxTry){
            count++;
            return true;
        }

         System.out.println("Retrying failed test : "
                    + result.getName()
                    + " Retry count : "
                    + count);
        return false;
    }

}
