__int64 *__fastcall sub_46EF35C0FC10(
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
        void *a57,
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
  void *v67; // [rsp+418h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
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
      *(_OWORD *)&STACK[0x7C8] = 0;
      v67 = &unk_46EF43E2F10D;
      a5 = &unk_46EF43E30680;
      a6 = sub_46EF3F57DA70;
      a7 = &unk_46EF43E2F007;
      a8 = &unk_46EF43E351E2;
      a9 = sub_46EF3F57F8F0;
      a10 = &unk_46EF43E2E589;
      a11 = &unk_46EF43E30FB0;
      a12 = sub_46EF3F57F550;
      a13 = &unk_46EF43E2E58F;
      a14 = &unk_46EF43E2E690;
      a15 = sub_46EF3F5D4670;
      a16 = &unk_46EF43E2EDEE;
      a17 = &unk_46EF43E30FB0;
      a18 = sub_46EF3F5D47F0;
      a19 = &unk_46EF43E2E589;
      a20 = &unk_46EF43E351F0;
      a21 = sub_46EF3F5D4A60;
      a22 = &unk_46EF43E2E719;
      a23 = &unk_46EF43E311BE;
      a24 = sub_46EF3F5D9350;
      a25 = &unk_46EF43E2E1FF;
      a26 = &unk_46EF43E2E210;
      a27 = sub_46EF3F5DB3E0;
      a28 = &unk_46EF43E2F09F;
      a29 = &unk_46EF43E2E210;
      a30 = sub_46EF3F5DD530;
      a31 = &unk_46EF43E2E562;
      a32 = &unk_46EF43E34671;
      a33 = sub_46EF3F5E00B0;
      a34 = &unk_46EF43E2E589;
      a35 = &unk_46EF43E35221;
      a36 = sub_46EF3F5E2B90;
      a37 = &unk_46EF43E2EDEE;
      a38 = &unk_46EF43E3522A;
      a39 = sub_46EF3F5E2C90;
      a40 = &unk_46EF43E2E242;
      a41 = &unk_46EF43E35233;
      a42 = sub_46EF3F5E2D90;
      a43 = &unk_46EF43E35240;
      a44 = &unk_46EF43E35260;
      a45 = sub_46EF3F5E2E90;
      a46 = &unk_46EF43E35290;
      a47 = &unk_46EF43E352A5;
      a48 = sub_46EF3F5F8420;
      a49 = &unk_46EF43E352C0;
      a50 = &unk_46EF43E305D2;
      a51 = sub_46EF3F5FA380;
      a52 = &unk_46EF43E352E0;
      a53 = &unk_46EF43E305D2;
      a54 = sub_46EF3F6084F0;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E229;
      a57 = &unk_46EF3F6089C0;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2EC80;
      a60 = sub_46EF3F6089D0;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2ECA0;
      a63 = sub_46EF3F60AF50;
      a64 = &unk_46EF43E2E227;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2ECC0;
      STACK[0x608] = (unsigned __int64)sub_46EF3F609160;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0x620] = (unsigned __int64)sub_46EF3F609260;
      STACK[0x628] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x638] = (unsigned __int64)sub_46EF3F609DA0;
      STACK[0x640] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x650] = (unsigned __int64)sub_46EF3F60CC50;
      STACK[0x658] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x660] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x668] = (unsigned __int64)sub_46EF3F60EF30;
      STACK[0x670] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x678] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x680] = (unsigned __int64)sub_46EF3F60F000;
      STACK[0x688] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x690] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x698] = (unsigned __int64)sub_46EF3F60FC00;
      STACK[0x6A0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6A8] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x6B0] = (unsigned __int64)sub_46EF3F610E70;
      STACK[0x6B8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6C0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x6C8] = (unsigned __int64)sub_46EF3F611D30;
      STACK[0x6D0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6D8] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x6E0] = (unsigned __int64)sub_46EF3F616A10;
      STACK[0x6E8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x6F8] = (unsigned __int64)sub_46EF3F6171F0;
      STACK[0x700] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x710] = (unsigned __int64)sub_46EF3F617670;
      STACK[0x718] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x720] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x728] = (unsigned __int64)sub_46EF3F617A50;
      STACK[0x730] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x738] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x740] = (unsigned __int64)sub_46EF3F619A30;
      STACK[0x748] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x750] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x758] = (unsigned __int64)sub_46EF3F61A1B0;
      STACK[0x760] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x768] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x770] = (unsigned __int64)sub_46EF3F61A610;
      STACK[0x778] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x780] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x788] = (unsigned __int64)sub_46EF3F61DB30;
      STACK[0x790] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x798] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x7A0] = (unsigned __int64)sub_46EF3F61F940;
      STACK[0x7A8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x7B0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x7B8] = (unsigned __int64)sub_46EF3F61FFC0;
      STACK[0x7C0] = (unsigned __int64)&unk_46EF43E35300;
      STACK[0x7C8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x7D0] = (unsigned __int64)sub_46EF3F621170;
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
