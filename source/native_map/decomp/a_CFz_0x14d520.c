__int64 *__fastcall sub_46EF35C3D520(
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
        __int64 (__fastcall *a42)(),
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
        void *a54,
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
  void *v67; // [rsp+3F8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x6B8] = 0;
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
      v67 = &unk_46EF43E2E227;
      a5 = &unk_46EF43E3A8D0;
      a6 = sub_46EF3750F3F0;
      a7 = &unk_46EF43E2E997;
      a8 = &unk_46EF43E3A8EC;
      a9 = sub_46EF3750F550;
      a10 = &unk_46EF43E2E737;
      a11 = &unk_46EF43E3A8EC;
      a12 = sub_46EF37510080;
      a13 = &unk_46EF43E2E58F;
      a14 = &unk_46EF43E3A900;
      a15 = sub_46EF37510B20;
      a16 = &unk_46EF43E2E999;
      a17 = &unk_46EF43E3A910;
      a18 = sub_46EF37510C20;
      a19 = &unk_46EF43E2F10D;
      a20 = &unk_46EF43E3A930;
      a21 = sub_46EF37510DA0;
      a22 = &unk_46EF43E2E999;
      a23 = &unk_46EF43E3A950;
      a24 = sub_46EF375119F0;
      a25 = &unk_46EF43E2F4EC;
      a26 = &unk_46EF43E3A910;
      a27 = sub_46EF37511C10;
      a28 = &unk_46EF43E2F10D;
      a29 = &unk_46EF43E3A977;
      a30 = sub_46EF37517DD0;
      a31 = &unk_46EF43E2E781;
      a32 = &unk_46EF43E2F350;
      a33 = sub_46EF3751BE40;
      a34 = &unk_46EF43E2E719;
      a35 = &unk_46EF43E2E950;
      a36 = sub_46EF375213B0;
      a37 = &unk_46EF43E3A990;
      a38 = &unk_46EF43E3A9B0;
      a39 = &unk_46EF37522A00;
      a40 = &unk_46EF43E3A9E0;
      a41 = &unk_46EF43E34EF0;
      a42 = sub_46EF37522A10;
      a43 = &unk_46EF43E3AA00;
      a44 = &unk_46EF43E3A9B0;
      a45 = &unk_46EF375231A0;
      a46 = &unk_46EF43E3AA20;
      a47 = &unk_46EF43E3AA30;
      a48 = sub_46EF375231B0;
      a49 = &unk_46EF43E38FC0;
      a50 = &unk_46EF43E3AA50;
      a51 = sub_46EF375248A0;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E33140;
      a54 = &unk_46EF37525F50;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2EC80;
      a57 = sub_46EF37525F60;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2ECA0;
      a60 = sub_46EF37526850;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2ECC0;
      a63 = sub_46EF37528560;
      a64 = &unk_46EF43E2E227;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0x5E8] = (unsigned __int64)sub_46EF37528630;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5F8] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x600] = (unsigned __int64)sub_46EF37529170;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x618] = (unsigned __int64)sub_46EF3752A330;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x628] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x630] = (unsigned __int64)sub_46EF3752C620;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x640] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x648] = (unsigned __int64)sub_46EF3752C6F0;
      STACK[0x650] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x658] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x660] = (unsigned __int64)sub_46EF3752D2F0;
      STACK[0x668] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x670] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x678] = (unsigned __int64)sub_46EF3752E560;
      STACK[0x680] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x688] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x690] = (unsigned __int64)sub_46EF3752F420;
      STACK[0x698] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6A0] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x6A8] = (unsigned __int64)sub_46EF37531C60;
      STACK[0x6B0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6B8] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x6C0] = (unsigned __int64)sub_46EF37532440;
      STACK[0x6C8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6D0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x6D8] = (unsigned __int64)sub_46EF375328C0;
      STACK[0x6E0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x6E8] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x6F0] = (unsigned __int64)sub_46EF37532CA0;
      STACK[0x6F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x700] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x708] = (unsigned __int64)sub_46EF37534C80;
      STACK[0x710] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x718] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x720] = (unsigned __int64)sub_46EF37535400;
      STACK[0x728] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x730] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x738] = (unsigned __int64)sub_46EF37535860;
      STACK[0x740] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x748] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x750] = (unsigned __int64)sub_46EF37538D80;
      STACK[0x758] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x760] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x768] = (unsigned __int64)sub_46EF3753ABA0;
      STACK[0x770] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x778] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x780] = (unsigned __int64)sub_46EF3753B220;
      STACK[0x788] = (unsigned __int64)&unk_46EF43E3AA70;
      STACK[0x790] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x798] = (unsigned __int64)sub_46EF3753C3E0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            39);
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
