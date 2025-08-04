package nceh.examportal;

import java.sql.SQLException;

import nceh.utilities.MySqlConnection;

public interface stdResult {
	
	
	void add() throws ClassNotFoundException, SQLException;
	void addExamDetails() throws ClassNotFoundException, SQLException;
    void delete() throws ClassNotFoundException, SQLException;
    void result() throws ClassNotFoundException, SQLException;
    void update() throws ClassNotFoundException, SQLException;
    void dsp() throws ClassNotFoundException, SQLException;
    
}
