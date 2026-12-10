package com.comcast.crm.listenerutility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalysierImplementation implements IRetryAnalyzer  {
 int count =0;
 int finalCount = 3;
@Override
public boolean retry(ITestResult result) {
	while (count < finalCount) {
		count++;
	return true;
}
   return false;
 
  }
}
 

