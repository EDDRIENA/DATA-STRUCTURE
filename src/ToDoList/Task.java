/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ToDoList;

/**
 *
 * @author HP
 */
public class Task {
    
    private String taskName;
    private String remark;
    private String status;
 
    public Task(String taskName, String remark, String status) {
        this.taskName = taskName;
        this.remark = remark;
        this.status = status;
    }
 
    public String getTaskName() { return taskName; }
    public String getRemark()   { return remark; }
    public String getStatus()   { return status; }
 
    public void setTaskName(String taskName) { this.taskName = taskName; }
    public void setRemark(String remark)     { this.remark = remark; }
    public void setStatus(String status)     { this.status = status; }

 

    
}
