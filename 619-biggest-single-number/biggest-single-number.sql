-- select max(num) as num from( 
--     select num from Mynumbers
--     group by num
--     having count(num)=1
-- )as uniquenos;


select max(num) as num from(
select num from mynumbers
group by num
having count(num)=1
) singlenos;