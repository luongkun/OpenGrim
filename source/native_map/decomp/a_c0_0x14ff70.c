__int64 *__fastcall sub_46EF35C3FF70(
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
        void *a60,
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+3D8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x698] = 0;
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
      v67 = &unk_46EF43E2F3F2;
      a5 = &unk_46EF43E3AFC0;
      a6 = sub_46EF3687E150;
      a7 = &unk_46EF43E2F09F;
      a8 = &unk_46EF43E2EF60;
      a9 = sub_46EF3688DCB0;
      a10 = &unk_46EF43E2E81E;
      a11 = &unk_46EF43E2E23E;
      a12 = sub_46EF36881150;
      a13 = &unk_46EF43E2E612;
      a14 = &unk_46EF43E2F019;
      a15 = sub_46EF36881260;
      a16 = &unk_46EF43E2E2C0;
      a17 = &unk_46EF43E3B010;
      a18 = sub_46EF36881300;
      a19 = &unk_46EF43E2F007;
      a20 = &unk_46EF43E3B080;
      a21 = sub_46EF36889630;
      a22 = &unk_46EF43E2E719;
      a23 = &unk_46EF43E3B130;
      a24 = sub_46EF36889A40;
      a25 = &unk_46EF43E2EDEA;
      a26 = &unk_46EF43E3B190;
      a27 = sub_46EF36889DE0;
      a28 = &unk_46EF43E2E56A;
      a29 = &unk_46EF43E3B210;
      a30 = sub_46EF3688A1E0;
      a31 = &unk_46EF43E2E1FF;
      a32 = &unk_46EF43E3B250;
      a33 = sub_46EF3688A580;
      a34 = &unk_46EF43E2E354;
      a35 = &unk_46EF43E3B2A0;
      a36 = sub_46EF3688A7B0;
      a37 = &unk_46EF43E2E719;
      a38 = &unk_46EF43E3B2D0;
      a39 = sub_46EF3688A940;
      a40 = &unk_46EF43E2F3F2;
      a41 = &unk_46EF43E3B320;
      a42 = sub_46EF3688AAE0;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E3B360;
      a45 = sub_46EF3688ABA0;
      a46 = &unk_46EF43E2F4EC;
      a47 = &unk_46EF43E3B380;
      a48 = sub_46EF3688AC50;
      a49 = &unk_46EF43E2E8F7;
      a50 = &unk_46EF43E2E23E;
      a51 = sub_46EF3688B060;
      a52 = &unk_46EF43E2EDEC;
      a53 = &unk_46EF43E2E950;
      a54 = sub_46EF3688B3D0;
      a55 = &unk_46EF43E2EDEE;
      a56 = &unk_46EF43E3B440;
      a57 = sub_46EF3688B5C0;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E39340;
      a60 = &unk_46EF3688B7E0;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2EC80;
      a63 = sub_46EF3688B7F0;
      a64 = &unk_46EF43E2E227;
      STACK[0x5C0] = (unsigned __int64)&unk_46EF43E2ECA0;
      STACK[0x5C8] = (unsigned __int64)sub_46EF3688BF80;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5D8] = (unsigned __int64)&unk_46EF43E2ECC0;
      STACK[0x5E0] = (unsigned __int64)sub_46EF368948F0;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0x5F8] = (unsigned __int64)sub_46EF368949F0;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x610] = (unsigned __int64)sub_46EF36895530;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x628] = (unsigned __int64)sub_46EF368966E0;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x640] = (unsigned __int64)sub_46EF368975A0;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x650] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x658] = (unsigned __int64)sub_46EF36898570;
      STACK[0x660] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x668] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x670] = (unsigned __int64)sub_46EF36898D50;
      STACK[0x678] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x680] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x688] = (unsigned __int64)sub_46EF368991D0;
      STACK[0x690] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x698] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x6A0] = (unsigned __int64)sub_46EF368995B0;
      STACK[0x6A8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6B0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x6B8] = (unsigned __int64)sub_46EF3689B590;
      STACK[0x6C0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6C8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x6D0] = (unsigned __int64)sub_46EF3689BD10;
      STACK[0x6D8] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x6E0] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x6E8] = (unsigned __int64)sub_46EF3689C170;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6F8] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x700] = (unsigned __int64)sub_46EF3689F690;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x710] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x718] = (unsigned __int64)sub_46EF368A14B0;
      STACK[0x720] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x728] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x730] = (unsigned __int64)sub_46EF368A1B30;
      STACK[0x738] = (unsigned __int64)&unk_46EF43E3B480;
      STACK[0x740] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x748] = (unsigned __int64)sub_46EF368A2CE0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            37);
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
