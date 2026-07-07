testing done using ncat use following commands 

echo sensor_id=t1; value=60 | ncat -u localhost 3344
echo sensor_id=h1; value=60 | ncat -u localhost 3355
