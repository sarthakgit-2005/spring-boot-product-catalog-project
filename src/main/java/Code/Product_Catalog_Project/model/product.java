package Code.Product_Catalog_Project.model;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@NoArgsConstructor
@Table(name="product")

public class product {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	private int cost_per_unit;
	private String manfactured_by;

	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="category_id", nullable=false)
	@JsonIgnore
	private category category;
}


/*
Jackson : A suite of Data Processing tool for Java 
Primary Role: Serialization (Java to JSON) and Deserialization (JSON to Java).

@JsonIgnore : The purpose of @JsonIgnore is to break the serialization loop that occurs in a bidirectional (parent  left right arrow child) relationship:
*/

