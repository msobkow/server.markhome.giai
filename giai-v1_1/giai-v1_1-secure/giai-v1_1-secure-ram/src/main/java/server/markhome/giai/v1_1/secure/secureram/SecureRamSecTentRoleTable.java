
// Description: Java 25 in-memory RAM DbIO implementation for SecTentRole.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.secure.secureram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import server.markhome.giai.v1_1.busmodel.busmodel.buff.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	SecureRamSecTentRoleTable in-memory RAM DbIO implementation
 *	for SecTentRole.
 */
public class SecureRamSecTentRoleTable
	implements ISecureSecTentRoleTable
{
	private ISecureSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				SecureBuffSecTentRole > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				SecureBuffSecTentRole >();
	private Map< SecureBuffSecTentRoleByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffSecTentRole >> dictByTenantIdx
		= new HashMap< SecureBuffSecTentRoleByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffSecTentRole >>();
	private Map< SecureBuffSecTentRoleByNameIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffSecTentRole >> dictByNameIdx
		= new HashMap< SecureBuffSecTentRoleByNameIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffSecTentRole >>();
	private Map< SecureBuffSecTentRoleByUNameIdxKey,
			SecureBuffSecTentRole > dictByUNameIdx
		= new HashMap< SecureBuffSecTentRoleByUNameIdxKey,
			SecureBuffSecTentRole >();

	public SecureRamSecTentRoleTable( ISecureSchema argSchema ) {
		schema = argSchema;
	}

	public SecureBuffSecTentRole ensureRec(ISecureSecTentRole rec) {
		return (((SecureBuffSecTentRoleFactoryService)(schema.getSecureBuffFactory().getFactorySecTentRole())).ensureRec(rec));
	}

	@Override
	public ISecureSecTentRole createSecTentRole( ISecureAuthorization Authorization,
		ISecureSecTentRole iBuff )
	{
		final String S_ProcName = "createSecTentRole";
		
		SecureBuffSecTentRole Buff = (SecureBuffSecTentRole)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextSecTentRoleIdGen();
		Buff.setRequiredSecTentRoleId( pkey );
		SecureBuffSecTentRoleByTenantIdxKey keyTenantIdx = (SecureBuffSecTentRoleByTenantIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		SecureBuffSecTentRoleByNameIdxKey keyNameIdx = (SecureBuffSecTentRoleByNameIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByNameIdxKey();
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		SecureBuffSecTentRoleByUNameIdxKey keyUNameIdx = (SecureBuffSecTentRoleByUNameIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByUNameIdxKey();
		keyUNameIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SecTentRoleUNameIdx",
				"SecTentRoleUNameIdx",
				keyUNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"Owner",
						"SecTentRoleTenant",
						"SecTentRoleTenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableSecSysGrp().readDerivedByUNameIdx( Authorization,
						Buff.getRequiredName() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"SecTentRoleSysRole",
						"SecTentRoleSysRole",
						"SecSysGrp",
						"SecSysGrp",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole > subdictNameIdx;
		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			subdictNameIdx = dictByNameIdx.get( keyNameIdx );
		}
		else {
			subdictNameIdx = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole >();
			dictByNameIdx.put( keyNameIdx, subdictNameIdx );
		}
		subdictNameIdx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == ISecureSecTentRole.CLASS_CODE) {
				SecureBuffSecTentRole retbuff = ((SecureBuffSecTentRole)(schema.getSecureBuffFactory().getFactorySecTentRole().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public ISecureSecTentRole readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamSecTentRole.readDerived";
		ISecureSecTentRole buff;
		if( PKey == null ) {
			return( null );
		}
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecTentRole lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamSecTentRole.lockDerived";
		ISecureSecTentRole buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecTentRole[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "SecureRamSecTentRole.readAllDerived";
		ISecureSecTentRole[] retList = new ISecureSecTentRole[ dictByPKey.values().size() ];
		Iterator< SecureBuffSecTentRole > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public ISecureSecTentRole[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "SecureRamSecTentRole.readDerivedByTenantIdx";
		SecureBuffSecTentRoleByTenantIdxKey key = (SecureBuffSecTentRoleByTenantIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		ISecureSecTentRole[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new ISecureSecTentRole[ subdictTenantIdx.size() ];
			Iterator< SecureBuffSecTentRole > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole > subdictTenantIdx
				= new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new ISecureSecTentRole[0];
		}
		return( recArray );
	}

	@Override
	public ISecureSecTentRole[] readDerivedByNameIdx( ISecureAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "SecureRamSecTentRole.readDerivedByNameIdx";
		SecureBuffSecTentRoleByNameIdxKey key = (SecureBuffSecTentRoleByNameIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByNameIdxKey();

		key.setRequiredName( Name );
		ISecureSecTentRole[] recArray;
		if( dictByNameIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole > subdictNameIdx
				= dictByNameIdx.get( key );
			recArray = new ISecureSecTentRole[ subdictNameIdx.size() ];
			Iterator< SecureBuffSecTentRole > iter = subdictNameIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole > subdictNameIdx
				= new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole >();
			dictByNameIdx.put( key, subdictNameIdx );
			recArray = new ISecureSecTentRole[0];
		}
		return( recArray );
	}

	@Override
	public ISecureSecTentRole readDerivedByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId,
		String Name )
	{
		final String S_ProcName = "SecureRamSecTentRole.readDerivedByUNameIdx";
		SecureBuffSecTentRoleByUNameIdxKey key = (SecureBuffSecTentRoleByUNameIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByUNameIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredName( Name );
		ISecureSecTentRole buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecTentRole readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecTentRoleId )
	{
		final String S_ProcName = "SecureRamSecTentRole.readDerivedByIdIdx() ";
		ISecureSecTentRole buff;
		if( dictByPKey.containsKey( SecTentRoleId ) ) {
			buff = dictByPKey.get( SecTentRoleId );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecTentRole readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamSecTentRole.readRec";
		ISecureSecTentRole buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureSecTentRole.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecTentRole lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		ISecureSecTentRole buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureSecTentRole.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecTentRole[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "SecureRamSecTentRole.readAllRec";
		ISecureSecTentRole buff;
		ArrayList<ISecureSecTentRole> filteredList = new ArrayList<ISecureSecTentRole>();
		ISecureSecTentRole[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecTentRole.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new ISecureSecTentRole[0] ) );
	}

	@Override
	public ISecureSecTentRole readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecTentRoleId )
	{
		final String S_ProcName = "SecureRamSecTentRole.readRecByIdIdx() ";
		ISecureSecTentRole buff = readDerivedByIdIdx( Authorization,
			SecTentRoleId );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureSecTentRole.CLASS_CODE ) ) {
			return( (ISecureSecTentRole)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureSecTentRole[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "SecureRamSecTentRole.readRecByTenantIdx() ";
		ISecureSecTentRole buff;
		ArrayList<ISecureSecTentRole> filteredList = new ArrayList<ISecureSecTentRole>();
		ISecureSecTentRole[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecTentRole.CLASS_CODE ) ) {
				filteredList.add( (ISecureSecTentRole)buff );
			}
		}
		return( filteredList.toArray( new ISecureSecTentRole[0] ) );
	}

	@Override
	public ISecureSecTentRole[] readRecByNameIdx( ISecureAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "SecureRamSecTentRole.readRecByNameIdx() ";
		ISecureSecTentRole buff;
		ArrayList<ISecureSecTentRole> filteredList = new ArrayList<ISecureSecTentRole>();
		ISecureSecTentRole[] buffList = readDerivedByNameIdx( Authorization,
			Name );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecTentRole.CLASS_CODE ) ) {
				filteredList.add( (ISecureSecTentRole)buff );
			}
		}
		return( filteredList.toArray( new ISecureSecTentRole[0] ) );
	}

	@Override
	public ISecureSecTentRole readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId,
		String Name )
	{
		final String S_ProcName = "SecureRamSecTentRole.readRecByUNameIdx() ";
		ISecureSecTentRole buff = readDerivedByUNameIdx( Authorization,
			TenantId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureSecTentRole.CLASS_CODE ) ) {
			return( (ISecureSecTentRole)buff );
		}
		else {
			return( null );
		}
	}

	public ISecureSecTentRole updateSecTentRole( ISecureAuthorization Authorization,
		ISecureSecTentRole iBuff )
	{
		SecureBuffSecTentRole Buff = (SecureBuffSecTentRole)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		SecureBuffSecTentRole existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecTentRole",
				"Existing record not found",
				"Existing record not found",
				"SecTentRole",
				"SecTentRole",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecTentRole",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		SecureBuffSecTentRoleByTenantIdxKey existingKeyTenantIdx = (SecureBuffSecTentRoleByTenantIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		SecureBuffSecTentRoleByTenantIdxKey newKeyTenantIdx = (SecureBuffSecTentRoleByTenantIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		SecureBuffSecTentRoleByNameIdxKey existingKeyNameIdx = (SecureBuffSecTentRoleByNameIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByNameIdxKey();
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		SecureBuffSecTentRoleByNameIdxKey newKeyNameIdx = (SecureBuffSecTentRoleByNameIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByNameIdxKey();
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		SecureBuffSecTentRoleByUNameIdxKey existingKeyUNameIdx = (SecureBuffSecTentRoleByUNameIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		SecureBuffSecTentRoleByUNameIdxKey newKeyUNameIdx = (SecureBuffSecTentRoleByUNameIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSecTentRole",
					"SecTentRoleUNameIdx",
					"SecTentRoleUNameIdx",
					newKeyUNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecTentRole",
						"Owner",
						"Owner",
						"SecTentRoleTenant",
						"SecTentRoleTenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableSecSysGrp().readDerivedByUNameIdx( Authorization,
						Buff.getRequiredName() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecTentRole",
						"Container",
						"Container",
						"SecTentRoleSysRole",
						"SecTentRoleSysRole",
						"SecSysGrp",
						"SecSysGrp",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByTenantIdx.get( existingKeyTenantIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTenantIdx.containsKey( newKeyTenantIdx ) ) {
			subdict = dictByTenantIdx.get( newKeyTenantIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByNameIdx.get( existingKeyNameIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
			subdict = dictByNameIdx.get( newKeyNameIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole >();
			dictByNameIdx.put( newKeyNameIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecTentRole( ISecureAuthorization Authorization,
		ISecureSecTentRole iBuff )
	{
		final String S_ProcName = "SecureRamSecTentRoleTable.deleteSecTentRole() ";
		SecureBuffSecTentRole Buff = (SecureBuffSecTentRole)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		SecureBuffSecTentRole existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecTentRole",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		Object arrCheckSecTentRoleMembByRole[] = schema.getTableSecTentRoleMemb().readDerivedByTentRoleIdx( Authorization,
						existing.getRequiredSecTentRoleId() );
		if( arrCheckSecTentRoleMembByRole.length > 0 ) {
			schema.getTableSecTentRoleMemb().deleteSecTentRoleMembByTentRoleIdx( Authorization,
						existing.getRequiredSecTentRoleId() );
		}
		SecureBuffSecTentRoleByTenantIdxKey keyTenantIdx = (SecureBuffSecTentRoleByTenantIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		SecureBuffSecTentRoleByNameIdxKey keyNameIdx = (SecureBuffSecTentRoleByNameIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		SecureBuffSecTentRoleByUNameIdxKey keyUNameIdx = (SecureBuffSecTentRoleByUNameIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByUNameIdxKey();
		keyUNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, SecureBuffSecTentRole > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictByNameIdx.get( keyNameIdx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

	}
	@Override
	public void deleteSecTentRoleByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		SecureBuffSecTentRole cur;
		LinkedList<SecureBuffSecTentRole> matchSet = new LinkedList<SecureBuffSecTentRole>();
		Iterator<SecureBuffSecTentRole> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecTentRole> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecTentRole)(schema.getTableSecTentRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecTentRoleId() ));
			deleteSecTentRole( Authorization, cur );
		}
	}

	@Override
	public void deleteSecTentRoleByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argTenantId )
	{
		SecureBuffSecTentRoleByTenantIdxKey key = (SecureBuffSecTentRoleByTenantIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteSecTentRoleByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteSecTentRoleByTenantIdx( ISecureAuthorization Authorization,
		ISecureSecTentRoleByTenantIdxKey argKey )
	{
		SecureBuffSecTentRole cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffSecTentRole> matchSet = new LinkedList<SecureBuffSecTentRole>();
		Iterator<SecureBuffSecTentRole> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecTentRole> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecTentRole)(schema.getTableSecTentRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecTentRoleId() ));
			deleteSecTentRole( Authorization, cur );
		}
	}

	@Override
	public void deleteSecTentRoleByNameIdx( ISecureAuthorization Authorization,
		String argName )
	{
		SecureBuffSecTentRoleByNameIdxKey key = (SecureBuffSecTentRoleByNameIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByNameIdxKey();
		key.setRequiredName( argName );
		deleteSecTentRoleByNameIdx( Authorization, key );
	}

	@Override
	public void deleteSecTentRoleByNameIdx( ISecureAuthorization Authorization,
		ISecureSecTentRoleByNameIdxKey argKey )
	{
		SecureBuffSecTentRole cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffSecTentRole> matchSet = new LinkedList<SecureBuffSecTentRole>();
		Iterator<SecureBuffSecTentRole> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecTentRole> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecTentRole)(schema.getTableSecTentRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecTentRoleId() ));
			deleteSecTentRole( Authorization, cur );
		}
	}

	@Override
	public void deleteSecTentRoleByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argTenantId,
		String argName )
	{
		SecureBuffSecTentRoleByUNameIdxKey key = (SecureBuffSecTentRoleByUNameIdxKey)schema.getSecureBuffFactory().getFactorySecTentRole().newByUNameIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredName( argName );
		deleteSecTentRoleByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteSecTentRoleByUNameIdx( ISecureAuthorization Authorization,
		ISecureSecTentRoleByUNameIdxKey argKey )
	{
		SecureBuffSecTentRole cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffSecTentRole> matchSet = new LinkedList<SecureBuffSecTentRole>();
		Iterator<SecureBuffSecTentRole> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecTentRole> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecTentRole)(schema.getTableSecTentRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecTentRoleId() ));
			deleteSecTentRole( Authorization, cur );
		}
	}
}
