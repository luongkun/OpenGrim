__int64 *__fastcall sub_46EF35C62DA0(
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
        void *a30,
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
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+328h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x5E8] = 0;
      v67 = &unk_46EF43E2F4EC;
      a5 = &unk_46EF43E3E56C;
      a6 = sub_46EF3AB2DA30;
      a7 = &unk_46EF43E2F342;
      a8 = &unk_46EF43E323B9;
      a9 = sub_46EF3AB39160;
      a10 = &unk_46EF43E2F33C;
      a11 = &unk_46EF43E2E210;
      a12 = sub_46EF3AB459F0;
      a13 = &unk_46EF43E2E81E;
      a14 = &unk_46EF43E2E570;
      a15 = sub_46EF3AB48E90;
      a16 = &unk_46EF43E2F340;
      a17 = &unk_46EF43E2E210;
      a18 = sub_46EF3AB55F30;
      a19 = &unk_46EF43E2E589;
      a20 = &unk_46EF43E2E210;
      a21 = sub_46EF3AB4EED0;
      a22 = &unk_46EF43E2E717;
      a23 = &unk_46EF43E2FA20;
      a24 = sub_46EF3AB67600;
      a25 = &unk_46EF43E2EDFF;
      a26 = &unk_46EF43E2F2E0;
      a27 = sub_46EF3AB71670;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2E229;
      a30 = &unk_46EF3AB75F90;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2E591;
      a33 = sub_46EF3AB75FA0;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E597;
      a36 = sub_46EF3AB78280;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E5A0;
      a39 = sub_46EF3AB78380;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E4C0;
      a42 = sub_46EF3AB78F80;
      a43 = &unk_46EF43E2E242;
      a44 = &unk_46EF43E33185;
      a45 = sub_46EF3AB7A1F0;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E3318B;
      a48 = sub_46EF3AB7C6D0;
      a49 = &unk_46EF43E2E242;
      a50 = &unk_46EF43E331A0;
      a51 = sub_46EF3AB7C7A0;
      a52 = &unk_46EF43E2E242;
      a53 = &unk_46EF43E2E4C0;
      a54 = sub_46EF3AB7D3A0;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E238;
      a57 = sub_46EF3AB7E610;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E23E;
      a60 = sub_46EF3AB7F4D0;
      a61 = &unk_46EF43E2E242;
      a62 = &unk_46EF43E2E250;
      a63 = sub_46EF3AB8CBB0;
      a64 = &unk_46EF43E2E227;
      STACK[0x510] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x518] = (unsigned __int64)sub_46EF3AB8D390;
      STACK[0x520] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x528] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x530] = (unsigned __int64)sub_46EF3AB8D810;
      STACK[0x538] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x540] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x548] = (unsigned __int64)sub_46EF3AB8DBF0;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x558] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x560] = (unsigned __int64)sub_46EF3AB8FBD0;
      STACK[0x568] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x570] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x578] = (unsigned __int64)sub_46EF3AB90350;
      STACK[0x580] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x588] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x590] = (unsigned __int64)sub_46EF3AB907B0;
      STACK[0x598] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5A0] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x5A8] = (unsigned __int64)sub_46EF3AB93CD0;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5B8] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x5C0] = (unsigned __int64)sub_46EF3AB95AF0;
      STACK[0x5C8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x5D8] = (unsigned __int64)sub_46EF3AB96170;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E402C0;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x5F0] = (unsigned __int64)sub_46EF3AB97320;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            30);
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
