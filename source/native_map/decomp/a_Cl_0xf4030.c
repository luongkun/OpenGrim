__int64 *__fastcall sub_46EF35BE4030(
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
      v60 = &unk_46EF43E2EF48;
      a5 = &unk_46EF43E2EF60;
      a6 = sub_46EF377E6860;
      a7 = &unk_46EF43E2EF75;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF377E7AD0;
      a10 = &unk_46EF43E2EF7E;
      a11 = &unk_46EF43E2EF90;
      a12 = sub_46EF377E8DD0;
      a13 = &unk_46EF43E2F662;
      a14 = &unk_46EF43E2E64E;
      a15 = sub_46EF377EA110;
      a16 = &unk_46EF43E2F665;
      a17 = &unk_46EF43E2E64E;
      a18 = sub_46EF377EA220;
      a19 = &unk_46EF43E2F668;
      a20 = &unk_46EF43E2F66B;
      a21 = sub_46EF377EA330;
      a22 = &unk_46EF43E2F674;
      a23 = &unk_46EF43E2F66B;
      a24 = sub_46EF377EA430;
      a25 = &unk_46EF43E2F677;
      a26 = &unk_46EF43E2F66B;
      a27 = sub_46EF377EA530;
      a28 = &unk_46EF43E2F67A;
      a29 = &unk_46EF43E2F66B;
      a30 = sub_46EF377EA630;
      a31 = &unk_46EF43E2F67D;
      a32 = &unk_46EF43E2F66B;
      a33 = sub_46EF377EA730;
      a34 = &unk_46EF43E2F680;
      a35 = &unk_46EF43E2E64E;
      a36 = sub_46EF377EA830;
      a37 = &unk_46EF43E2F683;
      a38 = &unk_46EF43E2E64E;
      a39 = sub_46EF377EA940;
      a40 = &unk_46EF43E2F686;
      a41 = &unk_46EF43E2E64E;
      a42 = sub_46EF377EAA50;
      a43 = &unk_46EF43E2F689;
      a44 = &unk_46EF43E2E64E;
      a45 = sub_46EF377EAB60;
      a46 = &unk_46EF43E2F68C;
      a47 = &unk_46EF43E2E64E;
      a48 = sub_46EF377EAC70;
      a49 = &unk_46EF43E2F68F;
      a50 = &unk_46EF43E2E64E;
      a51 = sub_46EF377EAD80;
      a52 = &unk_46EF43E2F692;
      a53 = &unk_46EF43E2F66B;
      a54 = sub_46EF377EAE90;
      a55 = &unk_46EF43E2F695;
      a56 = &unk_46EF43E2F698;
      a57 = sub_46EF377EAF90;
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
