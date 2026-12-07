__int64 *__fastcall sub_46EF35C172C0(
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
        void *a12,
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
        __int64 (__fastcall *a63)())
{
  __int64 *result; // rax
  __int64 v64; // rdx
  __int64 v65; // rsi
  void *v66; // [rsp+228h] [rbp+20h] BYREF

  result = a2;
  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *result;
    if ( *result != 0 )
    {
      v66 = &unk_46EF43E2E1FF;
      a5 = &unk_46EF43E2E713;
      a6 = sub_46EF36D2BEC0;
      a7 = &unk_46EF43E2E8A2;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF36D2BFC0;
      a10 = &unk_46EF43E2E227;
      a11 = &unk_46EF43E2F8D0;
      a12 = &unk_46EF36D2CB00;
      a13 = &unk_46EF43E2E227;
      a14 = &unk_46EF43E2E591;
      a15 = sub_46EF36D2CB10;
      a16 = &unk_46EF43E2E227;
      a17 = &unk_46EF43E2E597;
      a18 = sub_46EF36D2EF90;
      a19 = &unk_46EF43E2E227;
      a20 = &unk_46EF43E2E5A0;
      a21 = sub_46EF36D2F090;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2E4C0;
      a24 = sub_46EF36D2FC90;
      a25 = &unk_46EF43E2E587;
      a26 = &unk_46EF43E2E238;
      a27 = sub_46EF36D30F00;
      a28 = &unk_46EF43E2E354;
      a29 = &unk_46EF43E2E23E;
      a30 = sub_46EF36D31DC0;
      a31 = &unk_46EF43E2E612;
      a32 = &unk_46EF43E2E250;
      a33 = sub_46EF36D34540;
      a34 = &unk_46EF43E2E2C0;
      a35 = &unk_46EF43E2E270;
      a36 = sub_46EF36D34D20;
      a37 = &unk_46EF43E2E354;
      a38 = &unk_46EF43E2E270;
      a39 = sub_46EF36D351A0;
      a40 = &unk_46EF43E2E562;
      a41 = &unk_46EF43E2E2D0;
      a42 = sub_46EF36D35580;
      a43 = &unk_46EF43E2E2C0;
      a44 = &unk_46EF43E2E2F0;
      a45 = sub_46EF36D37560;
      a46 = &unk_46EF43E2E354;
      a47 = &unk_46EF43E2E2F0;
      a48 = sub_46EF36D37CE0;
      a49 = &unk_46EF43E2E56A;
      a50 = &unk_46EF43E2E360;
      a51 = sub_46EF36D38140;
      a52 = &unk_46EF43E2E242;
      a53 = &unk_46EF43E2E380;
      a54 = sub_46EF36D3B660;
      a55 = &unk_46EF43E2E242;
      a56 = &unk_46EF43E2E420;
      a57 = sub_46EF36D3D480;
      a58 = &unk_46EF43E2E2C0;
      a59 = &unk_46EF43E2E4C0;
      a60 = sub_46EF36D3DB00;
      a61 = &unk_46EF43E362D0;
      a62 = &unk_46EF43E2E23E;
      a63 = sub_46EF36D3ECC0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(
                            v65,
                            v64,
                            &v66,
                            20);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
  return result;
}
