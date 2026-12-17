
package co.sa.clsi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BRController {

	private BookRepo br;
	private RetvalsRepo rr;

	// Constructor Injection
	public BRController(BookRepo b, RetvalsRepo r) {
		this.br = b;
		this.rr = r;
	}

	@GetMapping("/sendval")
	public Retvals insVals() {

		int id = 120;

		Book b = br.findById(id).orElseThrow(() -> new RuntimeException("Book Not Found"));

		Retvals rv = rr.findById(id).orElseThrow(() -> new RuntimeException("Retvals Record Not Found"));

		String aa = b.toString();

		rv.setValsent(aa);
		rv.setSname("ServiceOne");

		return rr.save(rv);
	}
}
