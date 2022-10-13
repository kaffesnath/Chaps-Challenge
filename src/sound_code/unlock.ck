ModalBar bar => dac;

340 => bar.freq;

1 => bar.strike;
for(0 => int i; i < 20; i++){
    bar.freq() - 10 => bar.freq;
    10::ms => now;
}

25::ms => now;

1000 => bar.freq;

1 => bar.strike;
1::second => now;