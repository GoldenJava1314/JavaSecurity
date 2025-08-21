package aes;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

import util.KeyUtil;

public class AESSample {
	
	private static final String KEY = "012345678901234567890123456789AB"; 
	private static final String KEY2 = "012345678901234567890123456789AB"; 
	
	
	public static void main(String[] args) throws Exception {
		String originalText = "行政院宣布全民發放一萬元";
		System.out.printf("明文: %s%n", originalText);
		System.out.println("--------------------------------");
		
	     SecretKeySpec myKey = new SecretKeySpec(KEY.getBytes(),"AES" );
	     SecretKeySpec bossKey = new SecretKeySpec(KEY2.getBytes(),"AES" );
	     
	     byte[] encrypted = KeyUtil.encryptWithAESKey(myKey, originalText);
	     
	     System.out.printf("密文:%s%n",Arrays.toString(encrypted));
	     System.out.println("--------------------------------------");
	    
	     String output = KeyUtil.decryptWithAESKey(bossKey, encrypted);
	     System.out.println(output);
		 
	}
	
	

}
