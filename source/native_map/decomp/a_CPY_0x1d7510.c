__int64 *__fastcall sub_46EF35CC7510(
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
        void *a51,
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
  void *v67; // [rsp+3E8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x6A8] = 0;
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
      v67 = &unk_46EF43E2E587;
      a5 = &unk_46EF43E2E210;
      a6 = sub_46EF37B9D810;
      a7 = &unk_46EF43E2E2C0;
      a8 = &unk_46EF43E2E210;
      a9 = sub_46EF37BB9CB0;
      a10 = &unk_46EF43E2E8D8;
      a11 = &unk_46EF43E2E210;
      a12 = sub_46EF37BBEE70;
      a13 = &unk_46EF43E2EDD2;
      a14 = &unk_46EF43E2E210;
      a15 = sub_46EF37BBFD80;
      a16 = &unk_46EF43E2E999;
      a17 = &unk_46EF43E2E210;
      a18 = sub_46EF37BD0EF0;
      a19 = &unk_46EF43E2F10D;
      a20 = &unk_46EF43E2E210;
      a21 = sub_46EF37BD8020;
      a22 = &unk_46EF43E2F2B4;
      a23 = &unk_46EF43E4A1F0;
      a24 = sub_46EF37BDAD90;
      a25 = &unk_46EF43E2F4EC;
      a26 = &unk_46EF43E4A210;
      a27 = sub_46EF37BDD030;
      a28 = &unk_46EF43E2F09F;
      a29 = &unk_46EF43E2E210;
      a30 = sub_46EF37BDF4C0;
      a31 = &unk_46EF43E2F3F2;
      a32 = &unk_46EF43E2E210;
      a33 = sub_46EF37BE2BD0;
      a34 = &unk_46EF43E2F007;
      a35 = &unk_46EF43E2E210;
      a36 = sub_46EF37BEF380;
      a37 = &unk_46EF43E2E8A2;
      a38 = &unk_46EF43E2E210;
      a39 = sub_46EF37BF1580;
      a40 = &unk_46EF43E2F342;
      a41 = &unk_46EF43E2E210;
      a42 = sub_46EF37BFC980;
      a43 = &unk_46EF43E2E978;
      a44 = &unk_46EF43E4A230;
      a45 = sub_46EF37C01550;
      a46 = &unk_46EF43E4A24D;
      a47 = &unk_46EF43E4A260;
      a48 = sub_46EF37C03860;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E229;
      a51 = &unk_46EF37C04C60;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2EC80;
      a54 = sub_46EF37C04C70;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2ECA0;
      a57 = sub_46EF37C05400;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2ECC0;
      a60 = sub_46EF37C07110;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2ECF0;
      a63 = sub_46EF37C07210;
      a64 = &unk_46EF43E2E227;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x5D8] = (unsigned __int64)sub_46EF37C07D50;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x5F0] = (unsigned __int64)sub_46EF37C08F10;
      STACK[0x5F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x608] = (unsigned __int64)sub_46EF37C0B200;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x620] = (unsigned __int64)sub_46EF37C0B2D0;
      STACK[0x628] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x638] = (unsigned __int64)sub_46EF37C0BED0;
      STACK[0x640] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x650] = (unsigned __int64)sub_46EF37C0D140;
      STACK[0x658] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x660] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x668] = (unsigned __int64)sub_46EF37C0E000;
      STACK[0x670] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x678] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x680] = (unsigned __int64)sub_46EF37C14990;
      STACK[0x688] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x690] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x698] = (unsigned __int64)sub_46EF37C15170;
      STACK[0x6A0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6A8] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x6B0] = (unsigned __int64)sub_46EF37C155F0;
      STACK[0x6B8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x6C0] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x6C8] = (unsigned __int64)sub_46EF37C159D0;
      STACK[0x6D0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6D8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x6E0] = (unsigned __int64)sub_46EF37C179B0;
      STACK[0x6E8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x6F8] = (unsigned __int64)sub_46EF37C18130;
      STACK[0x700] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x710] = (unsigned __int64)sub_46EF37C18590;
      STACK[0x718] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x720] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x728] = (unsigned __int64)sub_46EF37C1BAB0;
      STACK[0x730] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x738] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x740] = (unsigned __int64)sub_46EF37C1D8C0;
      STACK[0x748] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x750] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x758] = (unsigned __int64)sub_46EF37C1DF40;
      STACK[0x760] = (unsigned __int64)&unk_46EF43E4A280;
      STACK[0x768] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x770] = (unsigned __int64)sub_46EF37C1F100;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            38);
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
