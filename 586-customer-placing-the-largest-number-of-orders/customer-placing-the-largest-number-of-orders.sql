select s.customer_number
from Orders s
Group by s.customer_number
order by count(*) desc
Limit 1