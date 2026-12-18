SELECT curr.id
FROM Weather curr
JOIN Weather prev 
    ON DATEDIFF(curr.recordDate, prev.recordDate) = 1
AND curr.temperature > prev.temperature;
