__int64 *__fastcall sub_46EF35C2E300(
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
        void *a39,
        void *a40,
        void *a41,
        void *a42,
        void *a43,
        void *a44,
        void *a45,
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
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+3B8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x678] = 0;
      *(_OWORD *)&STACK[0x688] = 0;
      *(_OWORD *)&STACK[0x698] = 0;
      *(_OWORD *)&STACK[0x6A8] = 0;
      *(_OWORD *)&STACK[0x6B8] = 0;
      *(_OWORD *)&STACK[0x6C8] = 0;
      *(_OWORD *)&STACK[0x6D8] = 0;
      *(_OWORD *)&STACK[0x6E8] = 0;
      *(_OWORD *)&STACK[0x6F8] = 0;
      *(_OWORD *)&STACK[0x708] = 0;
      v67 = &unk_46EF43E2F3A1;
      a5 = &unk_46EF43E30032;
      a6 = sub_46EF42389660;
      a7 = &unk_46EF43E2F344;
      a8 = &unk_46EF43E30040;
      a9 = sub_46EF4238DD10;
      a10 = &unk_46EF43E2E781;
      a11 = &unk_46EF43E30040;
      a12 = sub_46EF42390120;
      a13 = &unk_46EF43E2E562;
      a14 = &unk_46EF43E30040;
      a15 = sub_46EF42392500;
      a16 = &unk_46EF43E2E8A2;
      a17 = &unk_46EF43E38C40;
      a18 = sub_46EF42395280;
      a19 = &unk_46EF43E2E568;
      a20 = &unk_46EF43E38C60;
      a21 = sub_46EF42395C90;
      a22 = &unk_46EF43E2E612;
      a23 = &unk_46EF43E38C60;
      a24 = sub_46EF4239A370;
      a25 = &unk_46EF43E38C90;
      a26 = &unk_46EF43E30096;
      a27 = sub_46EF4239B380;
      a28 = &unk_46EF43E38CB0;
      a29 = &unk_46EF43E30096;
      a30 = sub_46EF423E4B50;
      a31 = &unk_46EF43E38CD0;
      a32 = &unk_46EF43E30096;
      a33 = sub_46EF424443D0;
      a34 = &unk_46EF43E38CF0;
      a35 = &unk_46EF43E30096;
      a36 = sub_46EF4245E0F0;
      a37 = &unk_46EF43E327C0;
      a38 = &unk_46EF43E327D1;
      a39 = &unk_46EF42524B80;
      a40 = &unk_46EF43E32050;
      a41 = &unk_46EF43E327D1;
      a42 = &unk_46EF42524B90;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E33140;
      a45 = &unk_46EF42524BA0;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2EC80;
      a48 = sub_46EF42524BB0;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2ECA0;
      a51 = sub_46EF42525340;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2ECC0;
      a54 = sub_46EF42527040;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2ECF0;
      a57 = sub_46EF42527140;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E4C0;
      a60 = sub_46EF42527C80;
      a61 = &unk_46EF43E2E242;
      a62 = &unk_46EF43E2E591;
      a63 = sub_46EF42528E30;
      a64 = &unk_46EF43E2E227;
      STACK[0x5A0] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x5A8] = (unsigned __int64)sub_46EF4252B110;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5B8] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x5C0] = (unsigned __int64)sub_46EF4252B1E0;
      STACK[0x5C8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x5D8] = (unsigned __int64)sub_46EF4252BDE0;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x5F0] = (unsigned __int64)sub_46EF4252D050;
      STACK[0x5F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x608] = (unsigned __int64)sub_46EF4252DF10;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x620] = (unsigned __int64)sub_46EF425310C0;
      STACK[0x628] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x638] = (unsigned __int64)sub_46EF425318A0;
      STACK[0x640] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x650] = (unsigned __int64)sub_46EF42531D20;
      STACK[0x658] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x660] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x668] = (unsigned __int64)sub_46EF42532100;
      STACK[0x670] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x678] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x680] = (unsigned __int64)sub_46EF425340E0;
      STACK[0x688] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x690] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x698] = (unsigned __int64)sub_46EF42534860;
      STACK[0x6A0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x6A8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x6B0] = (unsigned __int64)sub_46EF42534CC0;
      STACK[0x6B8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6C0] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x6C8] = (unsigned __int64)sub_46EF425381E0;
      STACK[0x6D0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6D8] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x6E0] = (unsigned __int64)sub_46EF4253A000;
      STACK[0x6E8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x6F8] = (unsigned __int64)sub_46EF4253A680;
      STACK[0x700] = (unsigned __int64)&unk_46EF43E38D10;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x710] = (unsigned __int64)sub_46EF4253B830;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            36);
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
