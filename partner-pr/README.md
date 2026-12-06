# Partner contribution: customer statistics endpoint

Do not add this controller to the main branch yourself before the partner's PR. The assignment requires the partner to create this feature on a branch and submit a Pull Request.

The partner should:

1. Create a branch in Adel's repository.
2. Add `app.contributor-student-id=<PARTNER_STUDENT_ID>` to `src/main/resources/application.properties`.
3. Add a `CustomerStatisticsController` in `com.adel.firstjavacrudrest`.
4. Use `CustomerService.count()` so the number is read dynamically from the database.
5. Test `GET /api/customers/statistics` and open a PR against `main`.

Suggested controller implementation for reference/review:

```java
package com.adel.firstjavacrudrest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerStatisticsController {

    public record CustomerStatistics(long totalCustomers, String contributorStudentId) {
    }

    private final CustomerService customerService;
    private final String contributorStudentId;

    public CustomerStatisticsController(
            CustomerService customerService,
            @Value("${app.contributor-student-id}") String contributorStudentId) {
        this.customerService = customerService;
        this.contributorStudentId = contributorStudentId;
    }

    @GetMapping("/statistics")
    public CustomerStatistics getStatistics() {
        return new CustomerStatistics(customerService.count(), contributorStudentId);
    }
}
```

Expected JSON shape (the number and ID below are illustrative):

```json
{
  "totalCustomers": 3,
  "contributorStudentId": "PARTNER_STUDENT_ID"
}
```

The partner must use their real Vistula student ID. `totalCustomers` must come from `customerService.count()` and must not be hardcoded.
