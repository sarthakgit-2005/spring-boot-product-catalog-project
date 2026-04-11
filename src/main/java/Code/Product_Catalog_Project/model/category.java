package Code.Product_Catalog_Project.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;


@Entity
@Data
@NoArgsConstructor
@Table(name="category")

public class category {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	private String description;
	
	//bi-directional relationship
	
	@OneToMany(mappedBy="category")
	private List<product> products;
}
