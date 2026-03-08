package com.utilities;

import com.constants.Enviornment;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtil {

    public static String readProperty(Enviornment env,String propertyName){

        File propfile=new File(System.getProperty("user.dir")+"//config//"+env+".properties");
        FileReader fileReader = null;
        Properties properties=new Properties();
        try {
            fileReader = new FileReader(propfile);
            properties.load(fileReader);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
       catch (IOException e) {
            throw new RuntimeException(e);
        }
        String value=properties.getProperty(propertyName.toUpperCase());
return value;

    }


}
