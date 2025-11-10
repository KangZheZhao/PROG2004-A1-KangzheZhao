public class HealthProfessional {
    // 必填实例变量：ID（仅数字）、姓名
    private int id;
    private String name;
    // 自定义通用属性：所属科室
    private String department;

    // 1. 默认构造函数
    public HealthProfessional() {}

    // 2. 全参构造函数
    public HealthProfessional(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // 3. 打印所有属性的方法
    public void printDetails() {
        System.out.println("Health Professional ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }

    // Getter方法（后续预约类、取消预约功能需获取ID和姓名，封装性要求）
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    // Setter方法（可选，用于后续修改属性）
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}