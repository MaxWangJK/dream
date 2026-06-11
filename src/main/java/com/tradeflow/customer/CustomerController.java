package com.tradeflow.customer;
import com.tradeflow.common.*; import jakarta.validation.Valid; import jakarta.validation.constraints.NotBlank; import org.springframework.data.domain.*; import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/customers")
public class CustomerController {
 private final CustomerRepository repo; public CustomerController(CustomerRepository repo){this.repo=repo;}
 public record CustomerRequest(@NotBlank String name,String companyName,String country,String website,String address,String source,CustomerLevel level,CustomerStatus status,Long ownerId,String remark){}
 @GetMapping public ApiResponse<PageResponse<Customer>> list(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){ return ApiResponse.ok(PageResponse.from(repo.findByDeletedFalse(PageRequest.of(page,size,Sort.by(Sort.Direction.DESC,"updatedAt"))))); }
 @PostMapping public ApiResponse<Customer> create(@Valid @RequestBody CustomerRequest r){ var c=new Customer(); apply(c,r); return ApiResponse.created(repo.save(c)); }
 @GetMapping("/{id}") public ApiResponse<Customer> get(@PathVariable Long id){ return ApiResponse.ok(find(id)); }
 @PutMapping("/{id}") public ApiResponse<Customer> update(@PathVariable Long id,@Valid @RequestBody CustomerRequest r){ var c=find(id); apply(c,r); return ApiResponse.ok(repo.save(c)); }
 @DeleteMapping("/{id}") public ApiResponse<Void> delete(@PathVariable Long id){ var c=find(id); c.setDeleted(true); repo.save(c); return ApiResponse.ok(null); }
 private Customer find(Long id){ return repo.findById(id).filter(c->!c.isDeleted()).orElseThrow(()->new BusinessException("Customer not found")); }
 private void apply(Customer c, CustomerRequest r){ c.setName(r.name()); c.setCompanyName(r.companyName()); c.setCountry(r.country()); c.setWebsite(r.website()); c.setAddress(r.address()); c.setSource(r.source()); if(r.level()!=null)c.setLevel(r.level()); if(r.status()!=null)c.setStatus(r.status()); c.setOwnerId(r.ownerId()); c.setRemark(r.remark()); }
}
