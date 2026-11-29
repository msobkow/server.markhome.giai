
// Description: Java 25 in-memory RAM DbIO implementation for License.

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

package server.markhome.giai.v1_1.internet.internetram;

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
 *	InterNetRamLicenseTable in-memory RAM DbIO implementation
 *	for License.
 */
public class InterNetRamLicenseTable
	implements IInterNetLicenseTable
{
	private IInterNetSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				InterNetBuffLicense > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				InterNetBuffLicense >();
	private Map< InterNetBuffLicenseByLicnTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffLicense >> dictByLicnTenantIdx
		= new HashMap< InterNetBuffLicenseByLicnTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffLicense >>();
	private Map< InterNetBuffLicenseByDomainIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffLicense >> dictByDomainIdx
		= new HashMap< InterNetBuffLicenseByDomainIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffLicense >>();
	private Map< InterNetBuffLicenseByUNameIdxKey,
			InterNetBuffLicense > dictByUNameIdx
		= new HashMap< InterNetBuffLicenseByUNameIdxKey,
			InterNetBuffLicense >();

	public InterNetRamLicenseTable( IInterNetSchema argSchema ) {
		schema = argSchema;
	}

	public InterNetBuffLicense ensureRec(IInterNetLicense rec) {
		return (((InterNetBuffLicenseFactoryService)(schema.getInterNetBuffFactory().getFactoryLicense())).ensureRec(rec));
	}

	@Override
	public IInterNetLicense createLicense( ISecureAuthorization Authorization,
		IInterNetLicense iBuff )
	{
		final String S_ProcName = "createLicense";
		
		InterNetBuffLicense Buff = (InterNetBuffLicense)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextLicenseIdGen();
		Buff.setRequiredId( pkey );
		InterNetBuffLicenseByLicnTenantIdxKey keyLicnTenantIdx = (InterNetBuffLicenseByLicnTenantIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByLicnTenantIdxKey();
		keyLicnTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffLicenseByDomainIdxKey keyDomainIdx = (InterNetBuffLicenseByDomainIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByDomainIdxKey();
		keyDomainIdx.setRequiredTopDomainId( Buff.getRequiredTopDomainId() );

		InterNetBuffLicenseByUNameIdxKey keyUNameIdx = (InterNetBuffLicenseByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByUNameIdxKey();
		keyUNameIdx.setRequiredTopDomainId( Buff.getRequiredTopDomainId() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"LicenseUNameIdx",
				"LicenseUNameIdx",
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
						"Owner",
						"Owner",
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
				if( null == schema.getTableTopDomain().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTopDomainId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"TopDomain",
						"TopDomain",
						"TopDomain",
						"TopDomain",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffLicense > subdictLicnTenantIdx;
		if( dictByLicnTenantIdx.containsKey( keyLicnTenantIdx ) ) {
			subdictLicnTenantIdx = dictByLicnTenantIdx.get( keyLicnTenantIdx );
		}
		else {
			subdictLicnTenantIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffLicense >();
			dictByLicnTenantIdx.put( keyLicnTenantIdx, subdictLicnTenantIdx );
		}
		subdictLicnTenantIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffLicense > subdictDomainIdx;
		if( dictByDomainIdx.containsKey( keyDomainIdx ) ) {
			subdictDomainIdx = dictByDomainIdx.get( keyDomainIdx );
		}
		else {
			subdictDomainIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffLicense >();
			dictByDomainIdx.put( keyDomainIdx, subdictDomainIdx );
		}
		subdictDomainIdx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IInterNetLicense.CLASS_CODE) {
				InterNetBuffLicense retbuff = ((InterNetBuffLicense)(schema.getInterNetBuffFactory().getFactoryLicense().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IInterNetLicense readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamLicense.readDerived";
		IInterNetLicense buff;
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
	public IInterNetLicense lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamLicense.lockDerived";
		IInterNetLicense buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetLicense[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "InterNetRamLicense.readAllDerived";
		IInterNetLicense[] retList = new IInterNetLicense[ dictByPKey.values().size() ];
		Iterator< InterNetBuffLicense > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IInterNetLicense[] readDerivedByLicnTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "InterNetRamLicense.readDerivedByLicnTenantIdx";
		InterNetBuffLicenseByLicnTenantIdxKey key = (InterNetBuffLicenseByLicnTenantIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByLicnTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IInterNetLicense[] recArray;
		if( dictByLicnTenantIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffLicense > subdictLicnTenantIdx
				= dictByLicnTenantIdx.get( key );
			recArray = new IInterNetLicense[ subdictLicnTenantIdx.size() ];
			Iterator< InterNetBuffLicense > iter = subdictLicnTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffLicense > subdictLicnTenantIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffLicense >();
			dictByLicnTenantIdx.put( key, subdictLicnTenantIdx );
			recArray = new IInterNetLicense[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetLicense[] readDerivedByDomainIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TopDomainId )
	{
		final String S_ProcName = "InterNetRamLicense.readDerivedByDomainIdx";
		InterNetBuffLicenseByDomainIdxKey key = (InterNetBuffLicenseByDomainIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByDomainIdxKey();

		key.setRequiredTopDomainId( TopDomainId );
		IInterNetLicense[] recArray;
		if( dictByDomainIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffLicense > subdictDomainIdx
				= dictByDomainIdx.get( key );
			recArray = new IInterNetLicense[ subdictDomainIdx.size() ];
			Iterator< InterNetBuffLicense > iter = subdictDomainIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffLicense > subdictDomainIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffLicense >();
			dictByDomainIdx.put( key, subdictDomainIdx );
			recArray = new IInterNetLicense[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetLicense readDerivedByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TopDomainId,
		String Name )
	{
		final String S_ProcName = "InterNetRamLicense.readDerivedByUNameIdx";
		InterNetBuffLicenseByUNameIdxKey key = (InterNetBuffLicenseByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByUNameIdxKey();

		key.setRequiredTopDomainId( TopDomainId );
		key.setRequiredName( Name );
		IInterNetLicense buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetLicense readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 Id )
	{
		final String S_ProcName = "InterNetRamLicense.readDerivedByIdIdx() ";
		IInterNetLicense buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetLicense readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamLicense.readRec";
		IInterNetLicense buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetLicense.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetLicense lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IInterNetLicense buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetLicense.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetLicense[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "InterNetRamLicense.readAllRec";
		IInterNetLicense buff;
		ArrayList<IInterNetLicense> filteredList = new ArrayList<IInterNetLicense>();
		IInterNetLicense[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetLicense.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IInterNetLicense[0] ) );
	}

	@Override
	public IInterNetLicense readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 Id )
	{
		final String S_ProcName = "InterNetRamLicense.readRecByIdIdx() ";
		IInterNetLicense buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetLicense.CLASS_CODE ) ) {
			return( (IInterNetLicense)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IInterNetLicense[] readRecByLicnTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "InterNetRamLicense.readRecByLicnTenantIdx() ";
		IInterNetLicense buff;
		ArrayList<IInterNetLicense> filteredList = new ArrayList<IInterNetLicense>();
		IInterNetLicense[] buffList = readDerivedByLicnTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetLicense.CLASS_CODE ) ) {
				filteredList.add( (IInterNetLicense)buff );
			}
		}
		return( filteredList.toArray( new IInterNetLicense[0] ) );
	}

	@Override
	public IInterNetLicense[] readRecByDomainIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TopDomainId )
	{
		final String S_ProcName = "InterNetRamLicense.readRecByDomainIdx() ";
		IInterNetLicense buff;
		ArrayList<IInterNetLicense> filteredList = new ArrayList<IInterNetLicense>();
		IInterNetLicense[] buffList = readDerivedByDomainIdx( Authorization,
			TopDomainId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetLicense.CLASS_CODE ) ) {
				filteredList.add( (IInterNetLicense)buff );
			}
		}
		return( filteredList.toArray( new IInterNetLicense[0] ) );
	}

	@Override
	public IInterNetLicense readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TopDomainId,
		String Name )
	{
		final String S_ProcName = "InterNetRamLicense.readRecByUNameIdx() ";
		IInterNetLicense buff = readDerivedByUNameIdx( Authorization,
			TopDomainId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetLicense.CLASS_CODE ) ) {
			return( (IInterNetLicense)buff );
		}
		else {
			return( null );
		}
	}

	public IInterNetLicense updateLicense( ISecureAuthorization Authorization,
		IInterNetLicense iBuff )
	{
		InterNetBuffLicense Buff = (InterNetBuffLicense)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		InterNetBuffLicense existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateLicense",
				"Existing record not found",
				"Existing record not found",
				"License",
				"License",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateLicense",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		InterNetBuffLicenseByLicnTenantIdxKey existingKeyLicnTenantIdx = (InterNetBuffLicenseByLicnTenantIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByLicnTenantIdxKey();
		existingKeyLicnTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffLicenseByLicnTenantIdxKey newKeyLicnTenantIdx = (InterNetBuffLicenseByLicnTenantIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByLicnTenantIdxKey();
		newKeyLicnTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffLicenseByDomainIdxKey existingKeyDomainIdx = (InterNetBuffLicenseByDomainIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByDomainIdxKey();
		existingKeyDomainIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );

		InterNetBuffLicenseByDomainIdxKey newKeyDomainIdx = (InterNetBuffLicenseByDomainIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByDomainIdxKey();
		newKeyDomainIdx.setRequiredTopDomainId( Buff.getRequiredTopDomainId() );

		InterNetBuffLicenseByUNameIdxKey existingKeyUNameIdx = (InterNetBuffLicenseByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		InterNetBuffLicenseByUNameIdxKey newKeyUNameIdx = (InterNetBuffLicenseByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredTopDomainId( Buff.getRequiredTopDomainId() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateLicense",
					"LicenseUNameIdx",
					"LicenseUNameIdx",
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
						"updateLicense",
						"Owner",
						"Owner",
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTopDomain().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTopDomainId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateLicense",
						"Container",
						"Container",
						"TopDomain",
						"TopDomain",
						"TopDomain",
						"TopDomain",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, InterNetBuffLicense > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByLicnTenantIdx.get( existingKeyLicnTenantIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByLicnTenantIdx.containsKey( newKeyLicnTenantIdx ) ) {
			subdict = dictByLicnTenantIdx.get( newKeyLicnTenantIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffLicense >();
			dictByLicnTenantIdx.put( newKeyLicnTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByDomainIdx.get( existingKeyDomainIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByDomainIdx.containsKey( newKeyDomainIdx ) ) {
			subdict = dictByDomainIdx.get( newKeyDomainIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffLicense >();
			dictByDomainIdx.put( newKeyDomainIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteLicense( ISecureAuthorization Authorization,
		IInterNetLicense iBuff )
	{
		final String S_ProcName = "InterNetRamLicenseTable.deleteLicense() ";
		InterNetBuffLicense Buff = (InterNetBuffLicense)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		InterNetBuffLicense existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteLicense",
				pkey );
		}
		InterNetBuffLicenseByLicnTenantIdxKey keyLicnTenantIdx = (InterNetBuffLicenseByLicnTenantIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByLicnTenantIdxKey();
		keyLicnTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffLicenseByDomainIdxKey keyDomainIdx = (InterNetBuffLicenseByDomainIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByDomainIdxKey();
		keyDomainIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );

		InterNetBuffLicenseByUNameIdxKey keyUNameIdx = (InterNetBuffLicenseByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByUNameIdxKey();
		keyUNameIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, InterNetBuffLicense > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByLicnTenantIdx.get( keyLicnTenantIdx );
		subdict.remove( pkey );

		subdict = dictByDomainIdx.get( keyDomainIdx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

	}
	@Override
	public void deleteLicenseByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		InterNetBuffLicense cur;
		LinkedList<InterNetBuffLicense> matchSet = new LinkedList<InterNetBuffLicense>();
		Iterator<InterNetBuffLicense> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffLicense> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffLicense)(schema.getTableLicense().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteLicense( Authorization, cur );
		}
	}

	@Override
	public void deleteLicenseByLicnTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argTenantId )
	{
		InterNetBuffLicenseByLicnTenantIdxKey key = (InterNetBuffLicenseByLicnTenantIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByLicnTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteLicenseByLicnTenantIdx( Authorization, key );
	}

	@Override
	public void deleteLicenseByLicnTenantIdx( ISecureAuthorization Authorization,
		IInterNetLicenseByLicnTenantIdxKey argKey )
	{
		InterNetBuffLicense cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffLicense> matchSet = new LinkedList<InterNetBuffLicense>();
		Iterator<InterNetBuffLicense> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffLicense> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffLicense)(schema.getTableLicense().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteLicense( Authorization, cur );
		}
	}

	@Override
	public void deleteLicenseByDomainIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argTopDomainId )
	{
		InterNetBuffLicenseByDomainIdxKey key = (InterNetBuffLicenseByDomainIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByDomainIdxKey();
		key.setRequiredTopDomainId( argTopDomainId );
		deleteLicenseByDomainIdx( Authorization, key );
	}

	@Override
	public void deleteLicenseByDomainIdx( ISecureAuthorization Authorization,
		IInterNetLicenseByDomainIdxKey argKey )
	{
		InterNetBuffLicense cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffLicense> matchSet = new LinkedList<InterNetBuffLicense>();
		Iterator<InterNetBuffLicense> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffLicense> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffLicense)(schema.getTableLicense().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteLicense( Authorization, cur );
		}
	}

	@Override
	public void deleteLicenseByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argTopDomainId,
		String argName )
	{
		InterNetBuffLicenseByUNameIdxKey key = (InterNetBuffLicenseByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryLicense().newByUNameIdxKey();
		key.setRequiredTopDomainId( argTopDomainId );
		key.setRequiredName( argName );
		deleteLicenseByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteLicenseByUNameIdx( ISecureAuthorization Authorization,
		IInterNetLicenseByUNameIdxKey argKey )
	{
		InterNetBuffLicense cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffLicense> matchSet = new LinkedList<InterNetBuffLicense>();
		Iterator<InterNetBuffLicense> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffLicense> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffLicense)(schema.getTableLicense().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteLicense( Authorization, cur );
		}
	}
}
