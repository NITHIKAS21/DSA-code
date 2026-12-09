# Write your MySQL query statement below
select sample_id, dna_sequence, species, 
sum(if(dna_sequence like "ATG%",1,0)) as has_start,
sum(if(dna_sequence like "%TAA" or dna_sequence like "%TAG" or dna_sequence like "%TGA" ,1,0)) as has_stop,
sum(if(dna_sequence like "%ATAT%",1,0)) as has_atat,
sum(if(dna_sequence like "%GGG%",1,0)) as has_ggg
from samples
group by sample_id,dna_sequence;