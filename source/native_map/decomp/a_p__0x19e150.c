__int64 *__fastcall sub_46EF35C8E150(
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
        void *a33,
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
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+2E8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2E75B;
      a5 = &unk_46EF43E452E4;
      a6 = sub_46EF3F389ED0;
      a7 = &unk_46EF43E2EDE8;
      a8 = &unk_46EF43E36790;
      a9 = sub_46EF3F389F70;
      a10 = &unk_46EF43E2E85E;
      a11 = &unk_46EF43E452F0;
      a12 = sub_46EF3F38D560;
      a13 = &unk_46EF43E2EDEC;
      a14 = &unk_46EF43E2E210;
      a15 = sub_46EF3F38D7C0;
      a16 = &unk_46EF43E2E781;
      a17 = &unk_46EF43E2E210;
      a18 = sub_46EF3F390610;
      a19 = &unk_46EF43E2E6CD;
      a20 = &unk_46EF43E45320;
      a21 = sub_46EF3F391CC0;
      a22 = &unk_46EF43E2E1FF;
      a23 = &unk_46EF43E45340;
      a24 = sub_46EF3F3935B0;
      a25 = &unk_46EF43E311B1;
      a26 = &unk_46EF43E45360;
      a27 = sub_46EF3F397390;
      a28 = &unk_46EF43E2F7E8;
      a29 = &unk_46EF43E45360;
      a30 = sub_46EF3F397B50;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2FFE0;
      a33 = &unk_46EF3F3984F0;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2EC80;
      a36 = sub_46EF3F398500;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2ECA0;
      a39 = sub_46EF3F398C90;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2ECC0;
      a42 = sub_46EF3F39A990;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2ECF0;
      a45 = sub_46EF3F39AA60;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E4C0;
      a48 = sub_46EF3F39B5A0;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E238;
      a51 = sub_46EF3F39C750;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E23E;
      a54 = sub_46EF3F39D610;
      a55 = &unk_46EF43E2E242;
      a56 = &unk_46EF43E2E250;
      a57 = sub_46EF3F39ED90;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E270;
      a60 = sub_46EF3F39F570;
      a61 = &unk_46EF43E2E242;
      a62 = &unk_46EF43E2E270;
      a63 = sub_46EF3F39F9F0;
      a64 = &unk_46EF43E2E2C0;
      STACK[0x4D0] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x4D8] = (unsigned __int64)sub_46EF3F39FDD0;
      STACK[0x4E0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x4E8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x4F0] = (unsigned __int64)sub_46EF3F3A1DB0;
      STACK[0x4F8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x500] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x508] = (unsigned __int64)sub_46EF3F3A2530;
      STACK[0x510] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x518] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x520] = (unsigned __int64)sub_46EF3F3A2990;
      STACK[0x528] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x538] = (unsigned __int64)sub_46EF3F3A5EB0;
      STACK[0x540] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x550] = (unsigned __int64)sub_46EF3F3A7CD0;
      STACK[0x558] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x568] = (unsigned __int64)sub_46EF3F3A8350;
      STACK[0x570] = (unsigned __int64)&unk_46EF43E45390;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x580] = (unsigned __int64)sub_46EF3F3A9500;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            28);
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
