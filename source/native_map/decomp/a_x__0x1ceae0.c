__int64 *__fastcall sub_46EF35CBEAE0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        void *a63,
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+408h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x6C8] = 0;
      *(_OWORD *)&STACK[0x6D8] = 0;
      *(_OWORD *)&STACK[0x6E8] = 0;
      *(_OWORD *)&STACK[0x6F8] = 0;
      *(_OWORD *)&STACK[0x708] = 0;
      *(_OWORD *)&STACK[0x718] = 0;
      *(_OWORD *)&STACK[0x728] = 0;
      *(_OWORD *)&STACK[0x738] = 0;
      *(_OWORD *)&STACK[0x748] = 0;
      *(_OWORD *)&STACK[0x758] = 0;
      *(_OWORD *)&STACK[0x768] = 0;
      *(_OWORD *)&STACK[0x778] = 0;
      *(_OWORD *)&STACK[0x788] = 0;
      *(_OWORD *)&STACK[0x798] = 0;
      *(_OWORD *)&STACK[0x7A8] = 0;
      *(_OWORD *)&STACK[0x7B8] = 0;
      v67 = &unk_46EF43E2E6CD;
      a5 = &unk_46EF43E314C6;
      a6 = sub_46EF42C6B8B0;
      a7 = &unk_46EF43E2F3A1;
      a8 = &unk_46EF43E2FF0C;
      a9 = sub_46EF42C6BCD0;
      a10 = &unk_46EF43E2EDFF;
      a11 = &unk_46EF43E2E23E;
      a12 = sub_46EF42C6E870;
      a13 = &unk_46EF43E2E978;
      a14 = &unk_46EF43E2E23E;
      a15 = sub_46EF42C6EBF0;
      a16 = &unk_46EF43E2EDEC;
      a17 = &unk_46EF43E2E642;
      a18 = sub_46EF42C6EF40;
      a19 = &unk_46EF43E2E1FF;
      a20 = &unk_46EF43E2E210;
      a21 = sub_46EF42C75370;
      a22 = &unk_46EF43E2E587;
      a23 = &unk_46EF43E323B9;
      a24 = sub_46EF42CA7400;
      a25 = &unk_46EF43E2EDE8;
      a26 = &unk_46EF43E2E210;
      a27 = sub_46EF42CC9AA0;
      a28 = &unk_46EF43E2E56C;
      a29 = &unk_46EF43E2E210;
      a30 = sub_46EF42CCDDE0;
      a31 = &unk_46EF43E49400;
      a32 = &unk_46EF43E49410;
      a33 = sub_46EF42CCECC0;
      a34 = &unk_46EF43E49430;
      a35 = &unk_46EF43E3E882;
      a36 = sub_46EF42CD27E0;
      a37 = &unk_46EF43E3CC70;
      a38 = &unk_46EF43E49440;
      a39 = sub_46EF42CD3C80;
      a40 = &unk_46EF43E40A53;
      a41 = &unk_46EF43E4944B;
      a42 = sub_46EF42CD3FB0;
      a43 = &unk_46EF43E40A60;
      a44 = &unk_46EF43E49458;
      a45 = sub_46EF42CD5470;
      a46 = &unk_46EF43E40A6D;
      a47 = &unk_46EF43E3E882;
      a48 = sub_46EF42CD6940;
      a49 = &unk_46EF43E3F00D;
      a50 = &unk_46EF43E49466;
      a51 = sub_46EF42CD7DE0;
      a52 = &unk_46EF43E3EA69;
      a53 = &unk_46EF43E3E882;
      a54 = sub_46EF42CD92B0;
      a55 = &unk_46EF43E311B1;
      a56 = &unk_46EF43E3E882;
      a57 = sub_46EF42CDC350;
      a58 = &unk_46EF43E2F7E8;
      a59 = &unk_46EF43E3E882;
      a60 = sub_46EF42CDF130;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E229;
      a63 = &unk_46EF42CE1E80;
      a64 = &unk_46EF43E2E227;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2EC80;
      STACK[0x5F8] = (unsigned __int64)sub_46EF42CE1E90;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E2ECA0;
      STACK[0x610] = (unsigned __int64)sub_46EF42CE2620;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E2ECC0;
      STACK[0x628] = (unsigned __int64)sub_46EF42CE4320;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0x640] = (unsigned __int64)sub_46EF42CE43F0;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x650] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x658] = (unsigned __int64)sub_46EF42CE4F30;
      STACK[0x660] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x668] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x670] = (unsigned __int64)sub_46EF42CE60E0;
      STACK[0x678] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x680] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x688] = (unsigned __int64)sub_46EF42CE83C0;
      STACK[0x690] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x698] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x6A0] = (unsigned __int64)sub_46EF42CE8490;
      STACK[0x6A8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6B0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x6B8] = (unsigned __int64)sub_46EF42CE9090;
      STACK[0x6C0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6C8] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x6D0] = (unsigned __int64)sub_46EF42CEA300;
      STACK[0x6D8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6E0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x6E8] = (unsigned __int64)sub_46EF42CEB1C0;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6F8] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x700] = (unsigned __int64)sub_46EF42CF4210;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x710] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x718] = (unsigned __int64)sub_46EF42CF49F0;
      STACK[0x720] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x728] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x730] = (unsigned __int64)sub_46EF42CF4E70;
      STACK[0x738] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x740] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x748] = (unsigned __int64)sub_46EF42CF5250;
      STACK[0x750] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x758] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x760] = (unsigned __int64)sub_46EF42CF59D0;
      STACK[0x768] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x770] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x778] = (unsigned __int64)sub_46EF42CF5E30;
      STACK[0x780] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x788] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x790] = (unsigned __int64)sub_46EF42CF9350;
      STACK[0x798] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x7A0] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x7A8] = (unsigned __int64)sub_46EF42CFB160;
      STACK[0x7B0] = (unsigned __int64)&unk_46EF43E49480;
      STACK[0x7B8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x7C0] = (unsigned __int64)sub_46EF42CFB7E0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            40);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
