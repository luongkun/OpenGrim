__int64 *__fastcall sub_46EF35C4AF80(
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
        void *a18,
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
        __int64 (__fastcall *a57)())
{
  __int64 *result; // rax
  __int64 v58; // rdx
  __int64 v59; // rsi
  void *v60; // [rsp+1F8h] [rbp+20h] BYREF

  result = a2;
  v58 = *a3;
  if ( *a3 != 0 )
  {
    v59 = *result;
    if ( *result != 0 )
    {
      v60 = &unk_46EF43E2F09F;
      a5 = &unk_46EF43E3CA32;
      a6 = sub_46EF377EB0E0;
      a7 = &unk_46EF43E2E589;
      a8 = &unk_46EF43E3CA40;
      a9 = sub_46EF377EB1D0;
      a10 = &unk_46EF43E2E587;
      a11 = &unk_46EF43E38EA0;
      a12 = sub_46EF377F3C80;
      a13 = &unk_46EF43E2E8D8;
      a14 = &unk_46EF43E2E23E;
      a15 = sub_46EF377F3E50;
      a16 = &unk_46EF43E2E354;
      a17 = &unk_46EF43E2E564;
      a18 = &unk_46EF377F4030;
      a19 = &unk_46EF43E2F38B;
      a20 = &unk_46EF43E3CA50;
      a21 = sub_46EF377F4040;
      a22 = &unk_46EF43E2F3F2;
      a23 = &unk_46EF43E3CA60;
      a24 = sub_46EF377FD630;
      a25 = &unk_46EF43E2F342;
      a26 = &unk_46EF43E36BE0;
      a27 = sub_46EF37803850;
      a28 = &unk_46EF43E2E719;
      a29 = &unk_46EF43E36C00;
      a30 = sub_46EF378039B0;
      a31 = &unk_46EF43E3CA75;
      a32 = &unk_46EF43E3CA90;
      a33 = sub_46EF37803AA0;
      a34 = &unk_46EF43E32AED;
      a35 = &unk_46EF43E3CAA0;
      a36 = sub_46EF37803CF0;
      a37 = &unk_46EF43E2E242;
      a38 = &unk_46EF43E2E250;
      a39 = sub_46EF37808580;
      a40 = &unk_46EF43E2E242;
      a41 = &unk_46EF43E2E270;
      a42 = sub_46EF37808D60;
      a43 = &unk_46EF43E2E2C0;
      a44 = &unk_46EF43E2E2D0;
      a45 = sub_46EF37809140;
      a46 = &unk_46EF43E2E242;
      a47 = &unk_46EF43E2E2F0;
      a48 = sub_46EF3780B120;
      a49 = &unk_46EF43E2E354;
      a50 = &unk_46EF43E2E360;
      a51 = sub_46EF3780B580;
      a52 = &unk_46EF43E2E242;
      a53 = &unk_46EF43E2E4C0;
      a54 = sub_46EF3780EAA0;
      a55 = &unk_46EF43E3CAE0;
      a56 = &unk_46EF43E2E23E;
      a57 = sub_46EF3780FC50;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v59 + 1720LL))(
                            v59,
                            v58,
                            &v60,
                            18);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v59 + 1824LL))(v59);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v59 + 128LL))(v59);
      }
    }
  }
  return result;
}
