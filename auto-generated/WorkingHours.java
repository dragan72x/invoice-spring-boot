
import javax.persistence.*;

@Entity
@Table(name = "working_hours")
public class WorkingHours {
    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "year")
    private Long year;

    @Column(name = "month")
    private null month;

    @Column(name = "working_days")
    private Long workingDays;

    @Column(name = "working_hours")
    private Long workingHours;

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getYear() {
        return this.year;
    }

    public void setYear(Long year) {
        this.year = year;
    }

    public null getMonth() {
        return this.month;
    }

    public void setMonth(null month) {
        this.month = month;
    }

    public Long getWorkingDays() {
        return this.workingDays;
    }

    public void setWorkingDays(Long workingDays) {
        this.workingDays = workingDays;
    }

    public Long getWorkingHours() {
        return this.workingHours;
    }

    public void setWorkingHours(Long workingHours) {
        this.workingHours = workingHours;
    }
}
