TriOsc osc => ADSR env => dac;

osc.freq(440);

osc.gain(0.1);

(20::ms, 200::ms, 0.5, 200::ms) => env.set;

env.keyOn();
100::ms=> now;
env.keyOff();

osc.freq(560);
env.keyOn();
100::ms => now;
env.keyOff();

1::second => now;